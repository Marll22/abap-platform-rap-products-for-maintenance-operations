{{ config(materialized='table') }}

-- Para Power BI: custo por mes e local funcional, com acumulado (window function).
with mensal as (

    select
        cal.ano_mes,
        l.local_funcional_id,
        l.descricao as local_descricao,
        l.planta,
        {{ arredondar('sum(f.valor_brl)') }} as custo_total
    from {{ ref('fct_custo_ordem') }} as f
    join {{ ref('dim_calendario') }} as cal on f.data_id = cal.data_id
    join {{ ref('dim_local_funcional') }} as l on f.local_funcional_id = l.local_funcional_id
    group by cal.ano_mes, l.local_funcional_id, l.descricao, l.planta

)

select
    *,
    sum(custo_total) over (
        partition by local_funcional_id
        order by ano_mes
        rows between unbounded preceding and current row
    ) as custo_acumulado
from mensal
