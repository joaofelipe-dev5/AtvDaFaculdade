# Atividade 09 - Framework Generico de Validacao

## Objetivo

Esta atividade cria uma API simples de validacao usando Generics.

O programa permite validar Cliente, Produto e Pedido usando a mesma classe generica:

```java
Validador<Cliente>
Validador<Produto>
Validador<Pedido>
```

## Interface funcional

A interface `RegraValidacao<T>` representa uma regra de validacao.

Ela possui apenas um metodo abstrato:

```java
String validar(T objeto);
```

Por ter apenas um metodo abstrato, ela pode ser usada com lambda.

Cada regra recebe um objeto do tipo `T` e retorna:

- `null`, se o objeto estiver valido naquela regra.
- uma mensagem de erro, se a regra falhar.

## Generics e o significado de T

Generics permitem criar codigo que trabalha com tipos diferentes sem perder seguranca de tipos.

Na classe `Validador<T>`, o `T` representa o tipo de objeto que sera validado.

Exemplos:

```java
Validador<Cliente> validadorCliente;
Validador<Produto> validadorProduto;
Validador<Pedido> validadorPedido;
```

Um `Validador<Cliente>` recebe regras de `Cliente`.
Um `Validador<Produto>` recebe regras de `Produto`.
Um `Validador<Pedido>` recebe regras de `Pedido`.

Isso evita, por exemplo, adicionar uma regra de Produto em um validador de Cliente.

## Como as regras sao adicionadas

A classe `Validador<T>` possui uma lista de regras:

```java
private final List<RegraValidacao<T>> regras;
```

O metodo `adicionarRegra` adiciona uma nova regra nessa lista.

Exemplo usado no codigo:

```java
new Validador<Cliente>()
        .adicionarRegra(cliente -> cliente.getNome().isBlank()
                ? "Nome nao pode estar vazio."
                : null)
        .adicionarRegra(cliente -> cliente.getIdade() <= 0
                ? "Idade deve ser maior que zero."
                : null);
```

Assim, varias validacoes podem ser combinadas no mesmo validador.

## Mensagens de erro

O metodo `validar` percorre todas as regras e guarda as mensagens de erro em uma lista.

Ele nao lanca uma excecao para cada erro, porque o objetivo e mostrar todos os problemas encontrados de uma vez.

Exemplo:

```text
Cliente invalido!

Erros encontrados:
Nome nao pode estar vazio.
Idade deve ser maior que zero.
```

## Reutilizacao

A reutilizacao acontece porque a classe `Validador<T>` nao precisa ser recriada para cada tipo de objeto.

A mesma estrutura generica funciona para:

```java
Validador<Cliente>
Validador<Produto>
Validador<Pedido>
```

Tambem e possivel adicionar novas regras sem modificar toda a logica de validacao.

Se for preciso validar outro atributo de Cliente, por exemplo, basta adicionar outra regra ao `Validador<Cliente>`.

## Interacao com o usuario

O `Main` usa `Scanner` e mostra um menu simples:

```text
===== SISTEMA DE VALIDACAO =====
1 - Validar Cliente
2 - Validar Produto
3 - Validar Pedido
0 - Sair
```

O usuario escolhe uma opcao, informa os dados e o programa mostra se o objeto e valido ou quais erros foram encontrados.
