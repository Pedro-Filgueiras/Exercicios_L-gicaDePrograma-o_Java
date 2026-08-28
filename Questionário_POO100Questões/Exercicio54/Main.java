package Questionário_POO100Questões.Exercicio54;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        NinjaHistorico obj = new NinjaHistorico(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Missão " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarMissao(valor);
        }

        obj.mostrarHistorico();

        scanner.close();
    }
}
