package Questionário_POO100Questões.Exercicio53;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Missão: ");
        String descricao = scanner.nextLine();

        MissaoTarefas obj = new MissaoTarefas(descricao);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Tarefa " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarTarefa(valor);
        }

        obj.mostrarTarefas();

        scanner.close();
    }
}
