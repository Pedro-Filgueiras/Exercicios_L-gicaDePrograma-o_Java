package Questionário_POO100Questões.Exercicio59;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Pontuação: ");
        int pontuacao = scanner.nextInt();
        scanner.nextLine();

        NinjaPontuacao ninja = new NinjaPontuacao(nome, pontuacao);
        ninja.mostrarPontuacao();

        scanner.close();
    }
}
