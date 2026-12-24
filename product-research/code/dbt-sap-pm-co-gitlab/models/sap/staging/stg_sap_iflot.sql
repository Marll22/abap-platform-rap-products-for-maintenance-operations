select
    tplnr as local_funcional_id,
    pltxt as descricao,
    substr(tplnr, 1, 4) as planta
from {{ source('sap', 'iflot') }}
