package Questionário_POO100Questões.Exercicio11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        NinjaEspecial obj = new NinjaEspecial();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        obj.setIdade(idade);

        System.out.print("Habilidade Especial: ");
        String habilidadeEspecial = scanner.nextLine();
        obj.setHabilidadeEspecial(habilidadeEspecial);

        System.out.println("Nome: " + obj.getNome());
        System.out.println("Idade: " + obj.getIdade());
        System.out.println("Habilidade Especial: " + obj.getHabilidadeEspecial());

        scanner.close();
    }
}
