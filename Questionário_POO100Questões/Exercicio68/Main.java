package Questionário_POO100Questões.Exercicio68;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Aldeia: ");
        String nomeAldeia = scanner.nextLine();

        AldeiaLideres obj = new AldeiaLideres(nomeAldeia);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Líder " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarLider(valor);
        }

        obj.mostrarLideres();

        scanner.close();
    }
}
