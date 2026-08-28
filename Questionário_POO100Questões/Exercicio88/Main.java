package Questionário_POO100Questões.Exercicio88;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        KazekagesSuna obj = new KazekagesSuna();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Kazekage " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarKazekage(valor);
        }

        obj.mostrarKazekages();

        scanner.close();
    }
}
