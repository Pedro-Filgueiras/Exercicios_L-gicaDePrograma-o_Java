package Questionário_POO100Questões.Exercicio01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Ninja ninja = new Ninja();

        System.out.print("Nome do ninja: ");
        String nome = scanner.nextLine();
        ninja.setNome(nome);
        System.out.print("Idade do ninja: ");
        int idade = scanner.nextInt();
        ninja.setIdade(idade);
        scanner.nextLine();

        System.out.println(ninja.getNome() + " " + ninja.getIdade());

        scanner.close();
    }
}
