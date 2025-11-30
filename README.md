----------------------------------------------------------------------------
Este é o arquivo README do projeto. Você deve descrever aqui o seu projeto.
Informe ao usuário (alguém que não sabe nada sobre este projeto!) tudo que
ele/ela precisa saber. Os comentários devem incluir, pelo menos:
------------------------------------------------------------------------

TÍTULO DO PROJETO: ChefAI - Assistente Culinário Inteligente.

OBJETIVO DO PROJETO: Desenvolver um sistema inteligente que ajuda usuários a evitarem o desperdício de alimentos. O software recebe uma lista de ingredientes disponíveis na casa do usuário e, utilizando a API de Inteligência Artificial do Google Gemini, sugere receitas rápidas (até 30 minutos) e práticas.

VERSÃO ou DATA: Novembro 2025.

![Diagrama de Classes][def];

COMO INICIAR O PROJETO:
1. Abra o projeto no BlueJ.
2. Certifique-se de que o arquivo config.properties existe na pasta raiz do projeto (veja instruções abaixo).
3. Localize a classe Sistema no diagrama.
4. Clique com o botão direito na classe Sistema.
5. Selecione a opção void main(String[] args).
6. Siga as instruções no Terminal para adicionar ingredientes e buscar receitas.

AUTORES: Julia Adorna do Amaral Mesadri.

INSTRUÇÕES PARA O USUÁRIO:
1. Configuração da API (Obrigatório)
- Para que o sistema funcione, é necessário configurar uma chave de API válida (Google Gemini). Por segurança, a chave não fica no código fonte.

- Crie um arquivo chamado config.properties dentro da pasta do projeto (a mesma pasta onde estão os arquivos .java e .class).

- Abra este arquivo com o Bloco de Notas.

Cole o seguinte conteúdo, substituindo "SUA_CHAVE" pela sua chave real do Google AI Studio:
api_key=SUA_CHAVE_DO_GOOGLE_AQUI
url_api=https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=

2. Funcionalidades do Sistema
- Adicionar Ingrediente: Permite inserir itens da sua despensa (ex: "Ovos", "Tomate").

- Buscar Receitas: O sistema consulta a IA e retorna 3 sugestões baseadas EXCLUSIVAMENTE nos seus ingredientes e com tempo de preparo curto.

3. Estrutura Técnica (Para Avaliação)
O projeto segue estritamente os padrões de POO:

- Encapsulamento: Atributos de Ingrediente e Receita são privados e acessados via métodos.

- Herança e Abstração: A classe Sugestor define o contrato abstrato, implementado pela classe concreta ChefGPT.

- Polimorfismo: O sistema trata qualquer sugestor (IA ou Offline) através da interface genérica, permitindo troca fácil de estratégia.

- Segurança: A chave de API é lida de arquivo externo, prevenindo exposição no código (Hard-coding).

[def]: diagrama_classes.png

## 📝 Exemplo de Uso

Abaixo, um exemplo de interação real no console do sistema:

```text
=== CHEF AI - SISTEMA INTELIGENTE ===

1. Adicionar Ingrediente
2. Buscar Receitas
3. Sair

> Opção: 1
Nome: Ovos
Quantidade: 3 unidades

> Opção: 1
Nome: Queijo
Quantidade: 200g

> Opção: 2
Consultando o Chef AI...

=== SUGESTÃO 1: Omelete de Queijo (10 min) ===
Ingredientes: Ovos, Queijo, Sal
Preparo: Bata os ovos com sal, coloque na frigideira e adicione o queijo...

=== SUGESTÃO 2: Ovos Mexidos Cremosos (8 min) ===
...