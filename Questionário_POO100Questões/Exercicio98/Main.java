package Questionário_POO100Questões.Exercicio98;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GuerraNinjaSenseis obj = new GuerraNinjaSenseis();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Sensei " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarSensei(valor);
        }

        obj.mostrarSenseis();

        scanner.close();
    }
}
