package Questionário_POO100Questões.Exercicio92;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ExameChuninVencedores obj = new ExameChuninVencedores();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Vencedor " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarVencedor(valor);
        }

        obj.mostrarVencedores();

        scanner.close();
    }
}
