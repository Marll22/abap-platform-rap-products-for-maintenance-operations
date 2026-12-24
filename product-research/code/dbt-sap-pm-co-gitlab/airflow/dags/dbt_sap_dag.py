"""Example DAG: runs the dbt project (SAP PM/CO) on Databricks through Cosmos.

Each dbt model and test becomes an Airflow task. The arrows follow the
project's ref() calls. The token lives in the Airflow connection
`databricks_default`. On MWAA, this file goes in the S3 bucket set for DAGs.

Deploy: copy the dbt project (the root of this repository) to the folder in
DBT_PROJECT_DIR, or set that environment variable to where it lives.

Note: this is a portfolio example. It was written to be read and explained,
and it has not been run on an Airflow or MWAA environment.
"""
import os
from datetime import datetime

from cosmos import DbtDag, ExecutionConfig, ProfileConfig, ProjectConfig
from cosmos.profiles import DatabricksTokenProfileMapping

DBT_PROJECT_DIR = os.getenv("DBT_PROJECT_DIR", "/usr/local/airflow/dags/dbt/treino")

profile_config = ProfileConfig(
    profile_name="treino",
    target_name="dev",
    profile_mapping=DatabricksTokenProfileMapping(
        conn_id="databricks_default",
        profile_args={"catalog": "workspace", "schema": "dbt_treino"},
    ),
)

dbt_sap_pm_co = DbtDag(
    dag_id="dbt_sap_pm_co",
    project_config=ProjectConfig(DBT_PROJECT_DIR),
    profile_config=profile_config,
    execution_config=ExecutionConfig(
        dbt_executable_path="/usr/local/airflow/dbt_venv/bin/dbt"
    ),
    schedule="@daily",
    start_date=datetime(2026, 1, 1),
    catchup=False,
    default_args={"retries": 2},
)


