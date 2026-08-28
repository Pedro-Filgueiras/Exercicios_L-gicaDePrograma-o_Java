package Questionário_POO100Questões.Exercicio69;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Aldeia: ");
        String nomeAldeia = scanner.nextLine();

        AldeiaClas obj = new AldeiaClas(nomeAldeia);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Clã " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarCla(valor);
        }

        obj.mostrarClas();

        scanner.close();
    }
}
