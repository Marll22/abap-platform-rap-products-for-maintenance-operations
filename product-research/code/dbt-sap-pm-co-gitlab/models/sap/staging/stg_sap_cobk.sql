select
    kokrs as area_controladoria,
    belnr as documento_co,
    cast(gjahr as int) as ano_fiscal,
    {{ sap_date('budat') }} as data_lancamento,
    {{ sap_date('bldat') }} as data_documento,
    kwaer as moeda,
    vrgng as operacao_co
from {{ source('sap', 'cobk') }}
