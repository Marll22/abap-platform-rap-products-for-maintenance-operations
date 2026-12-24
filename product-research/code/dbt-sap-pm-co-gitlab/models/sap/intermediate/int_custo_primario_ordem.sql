{{ config(materialized='ephemeral') }}

-- Custos PRIMARIOS lancados em ordens (exclui a liquidacao e os lancamentos nos centros de custo)
select
    c.*,
    k.data_lancamento,
    k.moeda
from {{ ref('stg_sap_coep') }} as c
join {{ ref('stg_sap_cobk') }} as k
    on c.area_controladoria = k.area_controladoria
   and c.documento_co = k.documento_co
   and c.ano_fiscal = k.ano_fiscal
where c.tipo_objeto = 'OR'
  and not c.eh_liquidacao
