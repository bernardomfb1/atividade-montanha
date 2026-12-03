# Controle de estoque

O programa cadastra três produtos e mostra a quantidade de cada um. Com até 2 unidades, aparece **Repor**. A partir de 3, aparece **Estoque OK**. No final, o programa mostra o total de unidades e quantos produtos precisam de reposição.

## Como rodar

Com o JDK instalado, abra o terminal na pasta do projeto e rode:

```sh
cd src
javac -encoding UTF-8 Main.java Produto.java
java Main
```

Digite o nome e a quantidade de cada produto quando o programa pedir.

## Testes

| Caso | Quantidades digitadas | Resultado |
| --- | --- | --- |
| Limite da reposição | 2, 3 e 5 | Só o primeiro precisa repor. Total de 10 unidades. |
| Estoque zerado | 0, 0 e 0 | Os três precisam repor. Total de 0 unidades. |
| Quantidade negativa | -1, depois 2, 3 e 1 | O programa pede a primeira quantidade de novo. O primeiro e o terceiro precisam repor. Total de 6 unidades. |

## Registro dos passos

### Etapa 1 — Leitura e classificação de um produto

- **Pergunta à IA.** Como conferir se a regra funciona para 2 e 3 unidades?
- **Ideia da resposta.** Comparar `<= 2` com `< 2` e ver o que acontece com cada valor.
- **O que fiz.** Usei `<= 2` para marcar **Repor**. Acima de 2, fica **Estoque OK**.
- **Como conferi.** Testei os dois valores. Com 2 apareceu **Repor**, e com 3, **Estoque OK**.

### Etapa 2 — Cadastro de três produtos com vetores e laços

- **Pergunta à IA.** Como acompanhar no papel o cadastro de Caneta (2), Caderno (3) e Lápis (5)?
- **Ideia da resposta.** Anotar a posição, o nome, a quantidade, o total e as reposições a cada volta do `for`.
- **O que fiz.** Fiz um teste de mesa antes de escrever o segundo `for`. Nessa versão, usei um vetor para os nomes e outro para as quantidades. O `while` pedia outro valor se a quantidade fosse negativa.
- **Como conferi.** O relatório bateu com o teste de mesa. Foram 10 unidades e 1 produto para repor. Também digitei `-5` e o programa pediu a quantidade de novo.

### Etapa 3 — Classe Produto e vetor de objetos

- **Pergunta à IA.** Como dividir as tarefas entre `Main` e `Produto`?
- **Ideia da resposta.** Pensar em quais dados e decisões pertencem a cada produto.
- **O que fiz.** Criei a classe `Produto` com nome e quantidade privados, construtor, getters e o método `precisaReposicao()`. No `Main`, troquei os dois vetores por um `Produto[]`.
- **Como conferi.** Repeti os três testes da tabela e obtive os mesmos resultados da versão com dois vetores.

## Perguntas de revisão

- **Por que 3 unidades dão Estoque OK?** Porque `3 <= 2` é falso.
- **Como o programa escolhe a posição do próximo produto?** O índice `i` do `for` começa em 0 e aumenta de 1 em 1.
- **O que a classe `Produto` decide?** O método `precisaReposicao()` retorna `true` se o produto tem até 2 unidades e `false` nos outros casos.
