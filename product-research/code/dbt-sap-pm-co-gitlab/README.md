# SAP PM/CO Analytics: dbt Core on Databricks

A dimensional model (star schema) for plant-maintenance cost analysis, built with
dbt Core on Databricks (Unity Catalog, Delta Lake, Spark SQL).

> **Data note:** all data is **synthetic**. It simulates SAP ECC tables from the
> Plant Maintenance (PM) and Controlling (CO) modules. No real company data is used.

## Business problem

Maintenance and controlling teams need to know what each piece of equipment costs,
by plant and by month. In SAP, that information lives in raw tables with technical
codes. This project turns them into trusted, tested tables ready for Power BI.

## Architecture

```mermaid
flowchart LR
    A["Raw data<br/>workspace.sap_raw<br/>7 SAP tables"] --> B["Staging<br/>7 views<br/>cleaning and types"]
    B --> C["Intermediate<br/>ephemeral<br/>primary cost"]
    C --> D["Marts<br/>star schema"]
    B --> D
    D --> E["Power BI"]
```

| Layer | What it does |
|---|---|
| Sources | 7 SAP tables loaded as text to preserve leading zeros: EQUI, IFLOT, QMEL, AUFK, AFIH, COBK, COEP |
| Staging | Renames columns, casts types, converts SAP dates (`yyyyMMdd`), removes duplicate maintenance notes with `ROW_NUMBER()` |
| Intermediate | Joins CO documents and excludes settlement postings (cost element 0000890000) |
| Marts | 6 dimensions, 2 fact tables, 3 reporting tables for Power BI |

## Dimensional model

**Fact grain:** `fct_custo_ordem` has one row per primary-cost posting on a maintenance order.

```mermaid
erDiagram
    dim_ordem ||--o{ fct_custo_ordem : "ordem_id"
    dim_equipamento ||--o{ fct_custo_ordem : "equipamento_id"
    dim_local_funcional ||--o{ fct_custo_ordem : "local_funcional_id"
    dim_centro_custo ||--o{ fct_custo_ordem : "centro_custo_id"
    dim_elemento_custo ||--o{ fct_custo_ordem : "elemento_custo_id"
    dim_calendario ||--o{ fct_custo_ordem : "data_id"
    dim_equipamento ||--o{ fct_nota_manutencao : "equipamento_id"
    fct_custo_ordem {
        string lancamento_id PK
        decimal valor_brl
        decimal quantidade
    }
    fct_nota_manutencao {
        string nota_id PK
        int tem_ordem
    }
```

## Built from a business-rules sheet

`mart_custo_planta_mes` (maintenance cost by plant, month and order type) was modeled
from a written business-rules sheet, as in day-to-day work: plant, primary cost only,
month by posting date, closed vs open orders, orders without cost center, BRL rounding
and a yearly running total. It ships with generic tests and three singular tests
(source-to-target reconciliation, closed + open = total, yearly running total).

## What is covered

- **Materializations:** view, table, ephemeral, incremental (with `unique_key`)
- **Seeds, snapshot** (history of equipment changes), **Jinja macros**, `ref`, `var`
- **Model contract** enforced on the main fact table
- **Packages:** `dbt_utils` (unique combination of columns)
- **58 data tests:** generic (`not_null`, `unique`, `accepted_values`, `relationships`,
  `unique_combination_of_columns`) and singular (source-to-target reconciliation,
  settlement nets to zero, business-rule checks)
- **Data quality warnings** (`severity: warn`) for known issues:
  50 duplicated maintenance notes and 52 orders without a cost center
- **CI/CD:** GitLab pipeline running `dbt deps` and `dbt build` on every merge request
- **Orchestration example:** `airflow/dags/dbt_sap_dag.py` is an Airflow DAG using
  Astronomer Cosmos, where each dbt model and test becomes a task. It was written to be
  read and explained and has not been run on an Airflow or MWAA environment.

## Results

`dbt build`: 79 items, **77 passed, 2 warnings, 0 errors**. The reconciliation test
confirms the total primary cost in the fact table matches the raw COEP source.

## How to run

1. Install Python 3.13, create a virtual environment and install the tools:
   `pip install dbt-core==1.12.6 dbt-databricks==1.13.0`
2. Create the raw tables in `workspace.sap_raw` (CSV files through a Unity Catalog Volume).
   The synthetic CSV files are not included in this repository.
3. Create a `profiles.yml` for the profile `treino` with your Databricks host, SQL
   Warehouse path, catalog `workspace` and schema `dbt_treino`. The token is read from an
   environment variable, so it never goes into the file.
4. Set your token (never commit it): `$env:DBT_DATABRICKS_TOKEN = "<token>"`
5. Install the packages: `dbt deps`
6. Run the project and its tests: `dbt build`

## Tech stack

dbt Core 1.12, dbt-databricks 1.13, dbt_utils, Databricks Free Edition (serverless SQL
Warehouse), Unity Catalog, Delta Lake, Spark SQL, Git, GitLab CI.