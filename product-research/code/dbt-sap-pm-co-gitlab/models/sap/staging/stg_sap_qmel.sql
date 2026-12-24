-- Remove as notas duplicadas: fica uma linha por QMNUM.
with origem as (

    select * from {{ source('sap', 'qmel') }}

),

numeradas as (

    select
        *,
        row_number() over (partition by qmnum order by qmdat desc) as rn
    from origem

)

select
    qmnum as nota_id,
    qmart as tipo_nota,
    qmtxt as descricao,
    equnr as equipamento_id,
    tplnr as local_funcional_id,
    {{ sap_date('qmdat') }} as data_nota,
    nullif(trim(aufnr), '') as ordem_id
from numeradas
where rn = 1
