{{ config(materialized='table') }}

-- Uma linha por dia. O intervalo pode ser alterado com --vars '{data_inicio: 2023-01-01}'.
with dias as (

    {{ calendario(var('data_inicio', '2024-01-01'), var('data_fim', '2026-12-31')) }}

)

select
    cast(year(data) * 10000 + month(data) * 100 + day(data) as int) as data_id,
    data,
    cast(year(data) as int) as ano,
    cast(month(data) as int) as mes,
    cast(quarter(data) as int) as trimestre,
    concat(cast(year(data) as string), '-', lpad(cast(month(data) as string), 2, '0')) as ano_mes,
    case month(data)
        when 1 then 'Janeiro' when 2 then 'Fevereiro' when 3 then 'Marco'
        when 4 then 'Abril' when 5 then 'Maio' when 6 then 'Junho'
        when 7 then 'Julho' when 8 then 'Agosto' when 9 then 'Setembro'
        when 10 then 'Outubro' when 11 then 'Novembro' else 'Dezembro'
    end as nome_mes
from dias
