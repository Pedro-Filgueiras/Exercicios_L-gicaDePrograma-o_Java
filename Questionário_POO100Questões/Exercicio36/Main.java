package Questionário_POO100Questões.Exercicio36;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Jutsu: ");
        String nome = scanner.nextLine();

        System.out.print("Poder: ");
        int poder = scanner.nextInt();
        scanner.nextLine();

        JutsuClassificado jutsu = new JutsuClassificado(nome, poder);
        jutsu.classificarPoder();

        scanner.close();
    }
}
