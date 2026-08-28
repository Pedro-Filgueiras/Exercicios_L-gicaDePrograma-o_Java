package Questionário_POO100Questões.Exercicio33;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome do ninja: ");
        String nome = scanner.nextLine();

        NinjaMulti ninja = new NinjaMulti(nome);

        System.out.print("Quantas habilidades deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Habilidade " + i + ": ");
            String habilidade = scanner.nextLine();
            ninja.addHabilidade(habilidade);
        }

        ninja.listarHabilidades();

        scanner.close();
    }
}
