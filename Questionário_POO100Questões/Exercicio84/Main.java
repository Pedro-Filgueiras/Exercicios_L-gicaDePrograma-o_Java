package Questionário_POO100Questões.Exercicio84;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Batalha: ");
        String nomeBatalha = scanner.nextLine();

        BatalhaChefesInvocados obj = new BatalhaChefesInvocados(nomeBatalha);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Chefe " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarChefe(valor);
        }

        obj.mostrarChefes();

        scanner.close();
    }
}
