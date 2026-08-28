package Questionário_POO100Questões.Exercicio61;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        NinjaExames obj = new NinjaExames(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Exame " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarExame(valor);
        }

        obj.mostrarExames();

        scanner.close();
    }
}
