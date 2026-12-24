-- OBJNR identifica o objeto: 'OR' + ordem  ou  'KS' + area + centro de custo.
-- KSTAR 0000890000 e o elemento de LIQUIDACAO (transfere o custo da ordem para o centro de custo).
select
    concat(kokrs, '-', belnr, '-', gjahr, '-', buzei) as lancamento_id,
    kokrs as area_controladoria,
    belnr as documento_co,
    buzei as item,
    cast(gjahr as int) as ano_fiscal,
    cast(perio as int) as periodo,
    objnr as objeto_co,
    substr(objnr, 1, 2) as tipo_objeto,
    case when substr(objnr, 1, 2) = 'OR' then substr(objnr, 3) end as ordem_id,
    case when substr(objnr, 1, 2) = 'KS' then substr(objnr, 7) end as centro_custo_id,
    kstar as elemento_custo_id,
    cast(wtgbtr as decimal(18, 2)) as valor_brl,
    cast(megbtr as decimal(18, 3)) as quantidade,
    wrttp as tipo_valor,
    case when kstar = '0000890000' then true else false end as eh_liquidacao
from {{ source('sap', 'coep') }}
