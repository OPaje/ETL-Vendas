import requests

BASE_URL = 'http://localhost:8080/venda'

def buscar_vendas():
    url = f'{BASE_URL}/all'

    try:
        resposta = requests.get(url)
        # O raise_for_status() gera um erro automaticamente se o status não for 200 (ex: 404)
        resposta.raise_for_status() 
        return resposta.json()
        
    except requests.exceptions.RequestException as e:
        print(f"Erro")
        return None  # Retorna vazio se der erro


def salvar_vendas(vendas):
    url = f'{BASE_URL}'

    try:
        resposta = requests.post(url, json=vendas)
        resposta.raise_for_status()
        if not resposta.text:
            return {'status': 'sucesso', 'mensagem': 'Salvo com sucesso'}

        return resposta.json()
    except requests.exceptions.RequestException as e:
        print("Erro")
        return None

def salvar_vendas_validas(vendas):
    url = f'{BASE_URL}/save/validas'

    try:
        resposta = requests.post(url, json=vendas)
        resposta.raise_for_status()
        if not resposta.text:
            return {'status': 'sucesso', 'mensagem': 'Salvo com sucesso'}
        return resposta.json()
    except requests.exceptions.RequestException as e:
        print('Erro')
        return None

def salvar_vendas_invalidas(vendas):
    url = f'{BASE_URL}/save/invalidas'

    try:
        resposta = requests.post(url, json=vendas)
        resposta.raise_for_status()
        if not resposta.text:
            return {'status': 'sucesso', 'mensagem': 'Salvo com sucesso'}
        return resposta.json()
    except requests.exceptions.RequestException as e:
        print(f'Erro: {e}')
        return None