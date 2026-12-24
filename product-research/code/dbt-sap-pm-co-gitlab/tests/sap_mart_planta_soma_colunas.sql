-- R4: custo_total deve ser igual a encerradas + abertas (tolerancia de R$ 0,01)
select planta, ano_mes, tipo_ordem, custo_total, custo_ordens_encerradas, custo_ordens_abertas
from {{ ref('mart_custo_planta_mes') }}
where abs(custo_total - (custo_ordens_encerradas + custo_ordens_abertas)) > 0.01
