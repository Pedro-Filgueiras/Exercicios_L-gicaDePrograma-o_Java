package Questionário_POO100Questões.Exercicio43;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Missao obj = new Missao();

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Participante " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarParticipante(valor);
        }

        obj.listarParticipantes();

        scanner.close();
    }
}
