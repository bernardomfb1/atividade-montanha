import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Produto[] estoque = new Produto[3];

        for (int i = 0; i < estoque.length; i++) {
            System.out.print("Nome do produto " + (i + 1) + ": ");
            String nome = teclado.nextLine();

            System.out.print("Quantidade: ");
            int quantidade = -1;
            while (quantidade < 0) {
                if (teclado.hasNextInt()) {
                    quantidade = teclado.nextInt();
                }
                teclado.nextLine();

                if (quantidade < 0) {
                    System.out.print("Digite um número inteiro maior ou igual a 0: ");
                }
            }

            estoque[i] = new Produto(nome, quantidade);
        }

        long total = 0;
        int reposicoes = 0;

        System.out.println();
        System.out.println("Relatório de estoque");

        for (Produto produto : estoque) {
            int quantidade = produto.getQuantidade();
            total += quantidade;

            String situacao = "Estoque OK";
            if (produto.precisaReposicao()) {
                situacao = "Repor";
                reposicoes++;
            }

            System.out.println(produto.getNome() + " | " + quantidade
                    + " unidade(s) | " + situacao);
        }

        System.out.println("Total de unidades: " + total);
        System.out.println("Produtos para repor: " + reposicoes);
        teclado.close();
    }
}
