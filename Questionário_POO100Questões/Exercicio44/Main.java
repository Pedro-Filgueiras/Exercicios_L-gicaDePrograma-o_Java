package Questionário_POO100Questões.Exercicio44;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AldeiaSenseis obj = new AldeiaSenseis();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Sensei " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarSensei(valor);
        }

        obj.listarSenseis();

        scanner.close();
    }
}
