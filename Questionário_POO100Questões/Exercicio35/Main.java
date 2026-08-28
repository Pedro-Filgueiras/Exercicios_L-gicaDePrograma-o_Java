package Questionário_POO100Questões.Exercicio35;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sensei: ");
        String nome = scanner.nextLine();

        System.out.print("Nota: ");
        int nota = scanner.nextInt();
        scanner.nextLine();

        SenseiAvaliado avaliacao = new SenseiAvaliado(nome, nota);
        avaliacao.avaliarSensei();

        scanner.close();
    }
}
