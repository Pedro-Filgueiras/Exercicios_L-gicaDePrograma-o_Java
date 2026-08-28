package Questionário_POO100Questões.Exercicio16;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AldeiaOculta obj = new AldeiaOculta();

        System.out.print("Aldeia: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Líder: ");
        String lider = scanner.nextLine();
        obj.setLider(lider);

        System.out.print("Símbolo: ");
        String simbolo = scanner.nextLine();
        obj.setSimbolo(simbolo);

        System.out.println("Aldeia: " + obj.getNome());
        System.out.println("Líder: " + obj.getLider());
        System.out.println("Símbolo: " + obj.getSimbolo());

        scanner.close();
    }
}
