package Questionário_POO100Questões.Exercicio45;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        NinjaJutsus obj = new NinjaJutsus();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Jutsu " + i + ": ");
            String valor = scanner.nextLine();
            obj.aprenderJutsu(valor);
        }

        obj.listarJutsus();

        scanner.close();
    }
}
