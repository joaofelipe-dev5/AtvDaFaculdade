# Atividade 14 - Injecao de Dependencia

Container simples que cria e injeta dependencias por Reflection.

## Como funciona
- `@Inject` marca os atributos que o container deve preencher.
- `Container.resolver(Classe)` instancia a classe e, recursivamente, cria e injeta
  cada dependencia.
- Injecao por campo: `Controlador` recebe o `Servico` via atributo `@Inject`.
- Injecao por construtor: `Servico` recebe o `Repositorio` pelos parametros do
  construtor, resolvidos pelo container.
- Dependencia nao encontrada: se o tipo for uma interface/classe abstrata sem
  implementacao, o container lanca um erro claro. `ServicoDefeituoso` depende de
  `Notificador` (interface sem implementacao) e o `Main` mostra esse tratamento.

## Relacao com IoC / Dependency Injection (Spring)
As classes nao criam suas proprias dependencias (nao existe `new Repositorio()`
dentro do `Servico`). Quem constroi e conecta tudo e o container, invertendo o
controle (IoC - Inversion of Control). E a mesma ideia do container do Spring:
ele le anotacoes como `@Autowired`/`@Inject` por Reflection, instancia os beans e
injeta uns nos outros. Este projeto e uma versao minima desse mecanismo.
