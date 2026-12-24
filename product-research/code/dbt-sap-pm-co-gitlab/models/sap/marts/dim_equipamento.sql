{{ config(materialized='table') }}

select
    equipamento_id,
    tipo_equipamento,
    descricao,
    data_instalacao,
    local_funcional_id
from {{ ref('stg_sap_equi') }}
