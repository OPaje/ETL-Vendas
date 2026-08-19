# %%
import pandas as pd
from api_request import buscar_vendas, salvar_vendas, salvar_vendas_invalidas, salvar_vendas_validas


df = pd.read_csv('../exercicio_etl_vendas.csv')
df
# %%
salvar_vendas(df.to_dict(orient='records'))

# %%
df_valido = df.drop_duplicates()

precos = (
  df_valido['preco_unitario']
  .str.replace('R$', '')
  .str.replace(',', '')
  .str.strip())

df_valido = df_valido.assign(
  preco_unitario = pd.to_numeric(precos, errors='coerce')
)

linhas_com_erros = df_valido[(df_valido['quantidade'] <= 0) | (df_valido['preco_unitario'] <= 0)]
df_valido.drop(linhas_com_erros.index, inplace=True)

df_valido = df_valido.reset_index(drop=True)

df_valido['valor_total'] = (
    df_valido['quantidade'] * df_valido['preco_unitario']
)


df_valido


# %%
salvar_vendas_validas(df_valido.to_dict(orient='records'))

# %%
salvar_vendas_invalidas(linhas_com_erros.to_dict(orient='records'))
# %%
