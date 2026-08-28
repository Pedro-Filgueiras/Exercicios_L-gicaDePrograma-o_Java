package Questionário_POO100Questões.Exercicio76;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AkatsukiMembros obj = new AkatsukiMembros();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Membro " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarMembro(valor);
        }

        obj.mostrarMembros();

        scanner.close();
    }
}
