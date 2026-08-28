package Questionário_POO100Questões.Exercicio20;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Hokage obj = new Hokage();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Nível Médico: ");
        int nivelMedico = scanner.nextInt();
        obj.setNivelMedico(nivelMedico);

        System.out.print("Mandato: ");
        int mandato = scanner.nextInt();
        obj.setMandato(mandato);

        System.out.println("Nome: " + obj.getNome());
        System.out.println("Nível Médico: " + obj.getNivelMedico());
        System.out.println("Mandato: " + obj.getMandato());

        scanner.close();
    }
}
