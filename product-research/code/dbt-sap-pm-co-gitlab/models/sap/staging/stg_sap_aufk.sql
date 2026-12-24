select
    aufnr as ordem_id,
    auart as tipo_ordem,
    ktext as descricao,
    {{ sap_date('erdat') }} as data_criacao,
    nullif(trim(kostv), '') as centro_custo_id,
    bukrs as empresa,
    estado as status_ordem
from {{ source('sap', 'aufk') }}
