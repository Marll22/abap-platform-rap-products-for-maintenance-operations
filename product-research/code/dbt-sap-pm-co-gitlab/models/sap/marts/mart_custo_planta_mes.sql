{{ config(materialized='table') }}

-- Custo de manutencao por planta e mes (ficha de regras nº 1)
with base as (

    select
        coalesce(l.planta, 'NAO_INFORMADA') as planta,
        cal.ano_mes,
        o.tipo_ordem,
        o.status_ordem,
        o.centro_custo_id,
        f.ordem_id,
        f.valor_brl
    from {{ ref('fct_custo_ordem') }} as f
    join {{ ref('dim_calendario') }} as cal on f.data_id = cal.data_id
    join {{ ref('dim_ordem') }} as o on f.ordem_id = o.ordem_id
    left join {{ ref('dim_local_funcional') }} as l on f.local_funcional_id = l.local_funcional_id

),

mensal as (

    select
        planta,
        ano_mes,
        tipo_ordem,
        count(distinct ordem_id) as qtd_ordens,
        {{ arredondar("sum(case when status_ordem = 'CLSD' then valor_brl else 0 end)") }} as custo_ordens_encerradas,
        {{ arredondar("sum(case when status_ordem = 'REL' then valor_brl else 0 end)") }} as custo_ordens_abertas,
        {{ arredondar("sum(valor_brl)") }} as custo_total,
        count(distinct case when centro_custo_id = 'NAO_INFORMADO' then ordem_id end) as qtd_ordens_sem_centro_custo
    from base
    group by planta, ano_mes, tipo_ordem

)

select
    *,
    sum(custo_total) over (
        partition by planta, left(ano_mes, 4)
        order by ano_mes
        range between unbounded preceding and current row
    ) as custo_acumulado_ano
from mensal