package Questionário_POO100Questões.Exercicio17;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Kazekage obj = new Kazekage();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        obj.setIdade(idade);

        System.out.print("Tempo de Mandato: ");
        int tempoMandato = scanner.nextInt();
        obj.setTempoMandato(tempoMandato);

        System.out.println("Nome: " + obj.getNome());
        System.out.println("Idade: " + obj.getIdade());
        System.out.println("Tempo de Mandato: " + obj.getTempoMandato());

        scanner.close();
    }
}
