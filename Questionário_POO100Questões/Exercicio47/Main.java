package Questionário_POO100Questões.Exercicio47;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sensei: ");
        String sensei = scanner.nextLine();

        TimeNinjaCompleto time = new TimeNinjaCompleto(sensei);

        System.out.print("Quantos ninjas deseja adicionar ao time? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Ninja " + i + ": ");
            String nome = scanner.nextLine();
            time.adicionarNinja(nome);
        }

        time.mostrarTime();

        scanner.close();
    }
}
