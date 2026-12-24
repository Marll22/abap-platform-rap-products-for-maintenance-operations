{{ config(materialized='table') }}

select
    ordem_id,
    tipo_ordem,
    case tipo_ordem
        when 'PM01' then 'Ordem de manutencao'
        when 'PM02' then 'Ordem de manutencao planejada'
        when 'PM03' then 'Ordem de reforma'
        else 'Outro'
    end as tipo_ordem_desc,
    descricao,
    data_criacao,
    status_ordem,
    empresa,
    coalesce(centro_custo_id, 'NAO_INFORMADO') as centro_custo_id
from {{ ref('stg_sap_aufk') }}
