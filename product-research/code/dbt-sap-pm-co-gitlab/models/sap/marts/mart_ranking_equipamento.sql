{{ config(materialized='table') }}

-- Ranking dos equipamentos que mais custaram (RANK).
select
    e.equipamento_id,
    e.descricao,
    e.tipo_equipamento,
    count(distinct f.ordem_id) as qtd_ordens,
    {{ arredondar('sum(f.valor_brl)') }} as custo_total,
    rank() over (order by sum(f.valor_brl) desc) as ranking
from {{ ref('fct_custo_ordem') }} as f
join {{ ref('dim_equipamento') }} as e on f.equipamento_id = e.equipamento_id
group by e.equipamento_id, e.descricao, e.tipo_equipamento
