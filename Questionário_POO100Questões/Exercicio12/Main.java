package Questionário_POO100Questões.Exercicio12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        NinjaUchiha obj = new NinjaUchiha();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        obj.setIdade(idade);

        System.out.print("Poder Kekkei Genkai: ");
        String poderKekkeiGenkai = scanner.nextLine();
        obj.setPoderKekkeiGenkai(poderKekkeiGenkai);

        System.out.println("Nome: " + obj.getNome());
        System.out.println("Idade: " + obj.getIdade());
        System.out.println("Poder Kekkei Genkai: " + obj.getPoderKekkeiGenkai());

        scanner.close();
    }
}
