{# Gera uma linha por dia entre duas datas (calendario para a dim_calendario). #}
{% macro calendario(inicio, fim) %}
{%- if target.type == 'databricks' -%}
select explode(sequence(to_date('{{ inicio }}'), to_date('{{ fim }}'), interval 1 day)) as data
{%- else -%}
select cast(unnest(generate_series(date '{{ inicio }}', date '{{ fim }}', interval 1 day)) as date) as data
{%- endif -%}
{% endmacro %}
