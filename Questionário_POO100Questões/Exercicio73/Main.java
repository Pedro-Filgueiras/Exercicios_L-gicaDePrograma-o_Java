package Questionário_POO100Questões.Exercicio73;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sensei: ");
        String nome = scanner.nextLine();

        SenseiAlunos obj = new SenseiAlunos(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Aluno " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarAluno(valor);
        }

        obj.mostrarAlunos();

        scanner.close();
    }
}
