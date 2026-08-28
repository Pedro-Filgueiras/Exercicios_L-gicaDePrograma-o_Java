package Questionário_POO100Questões.Exercicio57;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sensei: ");
        String nome = scanner.nextLine();
        SenseiAvaliador sensei = new SenseiAvaliador(nome);

        System.out.print("Aluno: ");
        String aluno = scanner.nextLine();

        System.out.print("Nota: ");
        int nota = scanner.nextInt();
        scanner.nextLine();

        sensei.avaliarAluno(aluno, nota);

        scanner.close();
    }
}
