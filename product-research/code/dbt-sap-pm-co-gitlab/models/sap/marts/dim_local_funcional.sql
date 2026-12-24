{{ config(materialized='table') }}

select
    local_funcional_id,
    descricao,
    planta
from {{ ref('stg_sap_iflot') }}
