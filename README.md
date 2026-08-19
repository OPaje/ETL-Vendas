# ETL de Dados de Vendas

Projeto desenvolvido para praticar a construção de um processo **ETL (Extract, Transform, Load)** utilizando Python, Pandas e uma API REST desenvolvida em Spring Boot.

O projeto simula um fluxo de processamento de dados de vendas, desde a leitura dos dados brutos até a validação, transformação e persistência dos registros processados.

## Objetivo

Praticar conceitos fundamentais de Engenharia e Análise de Dados, incluindo:

- Ingestão de dados a partir de arquivos CSV
- Limpeza e transformação de dados
- Tratamento de dados inválidos
- Remoção de registros duplicados
- Validação de dados
- Separação entre registros válidos e inválidos
- Integração com uma API REST
- Persistência dos dados processados

## Tecnologias

- **Python**
- **Pandas**
- **Requests**
- **Java**
- **Spring Boot**
- **API REST**

## Fluxo do ETL

```text
                 CSV
                  │
                  ▼
        ┌──────────────────┐
        │     Extract      │
        │                  │
        │ Leitura do CSV   │
        └────────┬─────────┘
                 │
                 ▼
        ┌──────────────────┐
        │    Transform     │
        │                  │
        │ Remoção de       │
        │ duplicidades     │
        │                  │
        │ Limpeza de       │
        │ preços           │
        │                  │
        │ Conversão de     │
        │ tipos            │
        │                  │
        │ Validação        │
        └────────┬─────────┘
                 │
          ┌──────┴──────┐
          ▼             ▼
       Válidos       Inválidos
          │             │
          └──────┬──────┘
                 ▼
        ┌──────────────────┐
        │       Load       │
        │                  │
        │     API REST     │
        │                  │
        │    Spring Boot   │
        └──────────────────┘
