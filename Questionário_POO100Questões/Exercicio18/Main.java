package Questionário_POO100Questões.Exercicio18;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        NinjaHyuga obj = new NinjaHyuga();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        obj.setIdade(idade);

        System.out.print("Clã: ");
        String clan = scanner.nextLine();
        obj.setClan(clan);

        System.out.println("Nome: " + obj.getNome());
        System.out.println("Idade: " + obj.getIdade());
        System.out.println("Clã: " + obj.getClan());

        scanner.close();
    }
}
