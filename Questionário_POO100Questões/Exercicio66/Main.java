package Questionário_POO100Questões.Exercicio66;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Batalha: ");
        String nomeBatalha = scanner.nextLine();

        BatalhaJutsus obj = new BatalhaJutsus(nomeBatalha);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Jutsu " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarJutsu(valor);
        }

        obj.mostrarJutsus();

        scanner.close();
    }
}
