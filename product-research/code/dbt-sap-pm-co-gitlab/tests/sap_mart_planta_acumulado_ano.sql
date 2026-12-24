-- R7: o maior acumulado do ano deve ser igual a soma do custo_total do ano, por planta
select
    planta,
    left(ano_mes, 4) as ano,
    sum(custo_total) as soma_ano,
    max(custo_acumulado_ano) as acumulado_final
from {{ ref('mart_custo_planta_mes') }}
group by planta, left(ano_mes, 4)
having abs(sum(custo_total) - max(custo_acumulado_ano)) > 0.01
