{{ config(materialized='table') }}

select
    cast(kstar as string) as elemento_custo_id,
    cast(nome_elemento_custo as string) as nome_elemento_custo
from {{ ref('seed_elemento_custo') }}
