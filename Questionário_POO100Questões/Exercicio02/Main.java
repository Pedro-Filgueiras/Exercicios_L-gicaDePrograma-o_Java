package Questionário_POO100Questões.Exercicio02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Jutsu jutsu = new Jutsu();

        System.out.print("Nome do jutsu: ");
        String nome = scanner.nextLine();
        jutsu.setNome(nome);
        System.out.print("Tipo do jutsu: ");
        String tipo = scanner.nextLine();
        jutsu.setTipo(tipo);

        System.out.println(jutsu.getNome() + jutsu.getTipo());

        scanner.close();
    }
}
