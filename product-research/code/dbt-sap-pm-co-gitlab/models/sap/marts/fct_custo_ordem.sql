{{ config(materialized='incremental', unique_key='lancamento_id', on_schema_change='fail') }}

-- Grao: uma linha de custo primario (item COEP) lancado em uma ordem de manutencao.
-- Incremental: reprocessa a partir da ultima data ja carregada; o unique_key evita duplicar.
select
    c.lancamento_id,
    c.ordem_id,
    a.equipamento_id,
    a.local_funcional_id,
    coalesce(o.centro_custo_id, 'NAO_INFORMADO') as centro_custo_id,
    c.elemento_custo_id,
    cast(year(c.data_lancamento) * 10000 + month(c.data_lancamento) * 100 + day(c.data_lancamento) as int) as data_id,
    c.data_lancamento,
    c.ano_fiscal,
    c.periodo,
    c.valor_brl,
    c.quantidade
from {{ ref('int_custo_primario_ordem') }} as c
left join {{ ref('stg_sap_afih') }} as a on c.ordem_id = a.ordem_id
left join {{ ref('stg_sap_aufk') }} as o on c.ordem_id = o.ordem_id

{% if is_incremental() %}
where c.data_lancamento >= (select max(data_lancamento) from {{ this }})
{% endif %}
