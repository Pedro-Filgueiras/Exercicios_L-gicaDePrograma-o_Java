package Questionário_POO100Questões.Exercicio99;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GuerraNinjaNinjas obj = new GuerraNinjaNinjas();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Ninja " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarNinja(valor);
        }

        obj.mostrarNinjas();

        scanner.close();
    }
}
