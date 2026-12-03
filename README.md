# Order Gateway System

Um sistema simples em Java que simula um **Gateway de Ordens** para o mercado financeiro. 

O projeto simula a entrada, validação e roteamento de ordens de negociação (compra e venda de ações), aplicando conceitos de Orientação a Objetos, salvando os dados em um banco MySQL e fornecendo um menu interativo pelo terminal.

---

## O que o projeto faz?

- **Cadastra Ordens:** Registra novas ordens de negociação com informações essenciais (ativo, quantidade, preço, tipo) e dados de roteamento (porta de entrada, limite de slippage e status).
- **Listagem Completa:** Exibe todas as ordens salvas no banco de dados.
- **Busca por Filtros:** Permite encontrar ordens rapidamente filtrando por **Código do Ativo** (ex: `PETR4`) ou por **Status** (ex: `VALIDADA`).

---

##  Estrutura do Projeto (Diagrama UML)

O sistema utiliza **herança**: a classe `OrdemGateway` herda os campos básicos da classe `Ordem` e adiciona as regras específicas do gateway.

```
classDiagram
    class Ordem {
        -Integer id
        -String codigoAtivo
        -Integer quantidade
        -Double preco
        -String tipoOrdem
        +calcularValorTotal() Double
        +exibirResumo() String
    }

    class OrdemGateway {
        -Integer portaEntrada
        -Double limiteSlippageMaximo
        -String statusRoteamento
        +validarSlippage(precoExecucao) boolean
        +atualizarStatus(novoStatus) void
        +exibirResumo() String
    }

    Ordem <-- OrdemGateway : Herança


<img width="1109" height="372" alt="Captura de tela_2026-11-29_16-46-36" src="https://github.com/user-attachments/assets/fc50fe28-8651-4114-9b11-2c79417bff69" />
