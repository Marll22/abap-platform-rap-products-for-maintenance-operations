{{ config(severity='warn') }}
-- Qualidade de dados: ordens sem centro de custo. Retorna AVISO (nao falha o build).
select ordem_id, descricao, status_ordem
from {{ ref('stg_sap_aufk') }}
where centro_custo_id is null
