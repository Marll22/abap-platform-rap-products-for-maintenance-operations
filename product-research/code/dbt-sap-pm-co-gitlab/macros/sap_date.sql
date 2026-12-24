{# Converte data SAP em texto (yyyyMMdd, ex: 20260930) para o tipo date.
   Databricks e DuckDB (usado so nos testes locais) tem funcoes diferentes. #}
{% macro sap_date(coluna) %}
{%- if target.type == 'databricks' -%}
to_date({{ coluna }}, 'yyyyMMdd')
{%- else -%}
cast(strptime({{ coluna }}, '%Y%m%d') as date)
{%- endif -%}
{% endmacro %}
