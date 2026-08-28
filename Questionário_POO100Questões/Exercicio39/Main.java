package Questionário_POO100Questões.Exercicio39;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        NinjaTitulado ninja = new NinjaTitulado(nome, titulo);
        ninja.concederTitulo();

        scanner.close();
    }
}
