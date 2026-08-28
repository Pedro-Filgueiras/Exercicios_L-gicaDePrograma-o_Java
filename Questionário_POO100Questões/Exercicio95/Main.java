package Questionário_POO100Questões.Exercicio95;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Aldeia: ");
        String nomeAldeia = scanner.nextLine();

        AldeiaEventosHistoricos obj = new AldeiaEventosHistoricos(nomeAldeia);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Evento " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarEvento(valor);
        }

        obj.mostrarEventos();

        scanner.close();
    }
}
