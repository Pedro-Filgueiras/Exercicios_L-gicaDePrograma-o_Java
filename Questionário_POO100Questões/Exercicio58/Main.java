package Questionário_POO100Questões.Exercicio58;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        NinjaBatalhas obj = new NinjaBatalhas(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Batalha " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarBatalha(valor);
        }

        obj.mostrarBatalhas();

        scanner.close();
    }
}
