{{ config(materialized='table') }}

-- Inclui o membro "NAO_INFORMADO" para as ordens sem centro de custo (boa pratica Kimball).
select
    cast(kostl as string) as centro_custo_id,
    cast(nome_centro_custo as string) as nome_centro_custo
from {{ ref('seed_centro_custo') }}

union all

select 'NAO_INFORMADO', 'NAO INFORMADO'
