-- Origem x destino: o total do mart deve ser igual ao total do fato (tolerancia de R$ 0,01)
with origem as (
    select sum(valor_brl) as total from {{ ref('fct_custo_ordem') }}
),
destino as (
    select sum(custo_total) as total from {{ ref('mart_custo_planta_mes') }}
)
select o.total as total_origem, d.total as total_destino
from origem as o
cross join destino as d
where abs(o.total - d.total) > 0.01
