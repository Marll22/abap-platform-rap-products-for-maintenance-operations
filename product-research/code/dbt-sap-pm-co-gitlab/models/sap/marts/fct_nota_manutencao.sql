{{ config(materialized='table') }}

-- Grao: uma nota de manutencao (ja sem duplicatas).
select
    nota_id,
    ordem_id,
    equipamento_id,
    local_funcional_id,
    cast(year(data_nota) * 10000 + month(data_nota) * 100 + day(data_nota) as int) as data_id,
    data_nota,
    tipo_nota,
    case when ordem_id is null then 0 else 1 end as tem_ordem
from {{ ref('stg_sap_qmel') }}
