select
    aufnr as ordem_id,
    equnr as equipamento_id,
    tplnr as local_funcional_id,
    qmnum as nota_id
from {{ source('sap', 'afih') }}
