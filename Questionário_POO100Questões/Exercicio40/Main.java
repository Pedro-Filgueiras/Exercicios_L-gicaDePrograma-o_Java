package Questionário_POO100Questões.Exercicio40;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Cargo anterior: ");
        String cargoAnterior = scanner.nextLine();

        System.out.print("Novo cargo: ");
        String novoCargo = scanner.nextLine();

        NinjaPromovido ninja = new NinjaPromovido(nome, cargoAnterior, novoCargo);
        ninja.promover();

        scanner.close();
    }
}
