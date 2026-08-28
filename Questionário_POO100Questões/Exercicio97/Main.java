package Questionário_POO100Questões.Exercicio97;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AkatsukiDerrotadaPor obj = new AkatsukiDerrotadaPor();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Time " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarTime(valor);
        }

        obj.mostrarTimes();

        scanner.close();
    }
}
