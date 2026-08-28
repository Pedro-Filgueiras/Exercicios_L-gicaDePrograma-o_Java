package Questionário_POO100Questões.Exercicio50;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome do ninja 1: ");
        String ninja1 = scanner.nextLine();
        System.out.print("Poder do ninja 1: ");
        int poder1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome do ninja 2: ");
        String ninja2 = scanner.nextLine();
        System.out.print("Poder do ninja 2: ");
        int poder2 = scanner.nextInt();
        scanner.nextLine();

        ComparadorPoderNinja comparador = new ComparadorPoderNinja(ninja1, poder1, ninja2, poder2);
        comparador.comparar();

        scanner.close();
    }
}
