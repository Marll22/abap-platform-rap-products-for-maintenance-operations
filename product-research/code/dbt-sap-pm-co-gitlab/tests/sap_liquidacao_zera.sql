-- A liquidacao tira o custo da ordem (valor negativo) e coloca no centro de custo (positivo).
-- A soma de todos os lancamentos de liquidacao deve ser zero.
select sum(valor_brl) as saldo_liquidacao
from {{ ref('stg_sap_coep') }}
where eh_liquidacao
having abs(sum(valor_brl)) > 0.01
