-- Reconciliacao origem x destino: o custo primario das ordens no raw (COEP) deve ser igual ao da fato.
-- O teste FALHA se retornar alguma linha.
with origem as (
    select sum(cast(wtgbtr as decimal(18, 2))) as total
    from {{ source('sap', 'coep') }}
    where substr(objnr, 1, 2) = 'OR'
      and kstar <> '0000890000'
),

destino as (
    select sum(valor_brl) as total
    from {{ ref('fct_custo_ordem') }}
)

select
    o.total as total_origem,
    d.total as total_destino
from origem as o
cross join destino as d
where abs(o.total - d.total) > 0.01
