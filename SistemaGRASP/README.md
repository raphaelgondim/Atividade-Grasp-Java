# Sistema de Cadastro de Produtos - GRASP

## Objetivo

Aplicar os princípios GRASP em uma aplicação Java simples.

## Padrões Utilizados

### 1. Creator

O padrão Creator foi aplicado na classe ProdutoController.

Justificativa:
O Controller possui todas as informações necessárias para criar um Produto (nome e preço), portanto ele é responsável por instanciar objetos Produto.

Trecho:

```java
Produto produto = new Produto(nome, preco);