package Questionário_POO100Questões.Exercicio79;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Batalha: ");
        String nomeBatalha = scanner.nextLine();

        BatalhaAtaquesEspeciais obj = new BatalhaAtaquesEspeciais(nomeBatalha);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Ataque " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarAtaque(valor);
        }

        obj.mostrarAtaques();

        scanner.close();
    }
}
