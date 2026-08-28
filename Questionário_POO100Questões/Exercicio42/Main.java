package Questionário_POO100Questões.Exercicio42;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Aldeia obj = new Aldeia();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Ninja " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarNinja(valor);
        }

        obj.listarNinjas();

        scanner.close();
    }
}
