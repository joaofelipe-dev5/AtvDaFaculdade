# Atividade 10 - Reflection: Inspecao de Classes

Programa que recebe o nome completo de uma classe em tempo de execucao e usa
Reflection para inspecionar sua estrutura.

## Como funciona
- `Main` le o nome da classe pelo teclado (ex.: `Produto` ou `java.lang.String`).
- `InspetorDeClasses` carrega a classe com `Class.forName` e a partir do `Class<?>`
  imprime: nome, modificadores, atributos, construtores e metodos (com tipos de
  parametro e retorno).
- Atributos privados sao marcados com `(privado)`.
- Metodos declarados na propria classe (`getDeclaredMethods`) sao separados dos
  metodos publicos, que incluem os herdados (`getMethods`).
- `Produto` e uma classe de exemplo para testar a inspecao.

## Inspecao sem conhecer a estrutura em tempo de compilacao
O nome da classe chega como texto (digitado pelo usuario), entao o codigo nunca
referencia o tipo diretamente e nao o conhece ao compilar. Mesmo assim, via
`Class<?>` e Reflection, conseguimos descobrir atributos, construtores e metodos
em tempo de execucao. E o mesmo mecanismo que ferramentas, IDEs e frameworks usam
para trabalhar com classes que so aparecem quando o programa esta rodando.
