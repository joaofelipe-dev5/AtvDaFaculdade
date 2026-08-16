# Exercício 5 — Carrinho de Compras

O projeto possui as classes `Produto`, `ItemCarrinho`, `Carrinho` e `Main`.

- `Produto` e `ItemCarrinho` são imutáveis: atributos `final` e sem setters.
- `Carrinho` controla sua lista interna com os métodos de adicionar, remover e consultar itens.
- `getItens()` usa `List.copyOf()`, impedindo que código externo modifique a coleção.
- O sistema calcula subtotal, desconto, frete e total.
- `ItemCarrinho` tem associação com `Produto`; o carrinho agrega itens e compõe sua lista interna.
- As validações usam `IllegalArgumentException`, tratada com `try/catch` no `Main`.
