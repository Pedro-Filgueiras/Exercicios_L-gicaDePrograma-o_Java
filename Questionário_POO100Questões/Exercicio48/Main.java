package Questionário_POO100Questões.Exercicio48;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Aldeia: ");
        String nome = scanner.nextLine();

        System.out.print("Líder: ");
        String lider = scanner.nextLine();

        System.out.print("Quantidade de ninjas: ");
        int ninjas = scanner.nextInt();
        scanner.nextLine();

        AldeiaInfo aldeia = new AldeiaInfo(nome, lider, ninjas);
        aldeia.mostrarInfo();

        scanner.close();
    }
}
