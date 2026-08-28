package Questionário_POO100Questões.Exercicio87;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        HokagesKonoha obj = new HokagesKonoha();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Hokage " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarHokage(valor);
        }

        obj.mostrarHokages();

        scanner.close();
    }
}
