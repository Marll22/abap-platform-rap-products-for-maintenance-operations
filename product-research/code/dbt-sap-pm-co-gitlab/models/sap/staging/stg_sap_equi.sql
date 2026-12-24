select
    equnr as equipamento_id,
    eqart as tipo_equipamento,
    eqktx as descricao,
    tplnr as local_funcional_id,
    {{ sap_date('inbdt') }} as data_instalacao
from {{ source('sap', 'equi') }}
