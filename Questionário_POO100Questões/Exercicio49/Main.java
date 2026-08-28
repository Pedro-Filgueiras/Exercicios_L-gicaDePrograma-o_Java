package Questionário_POO100Questões.Exercicio49;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Jutsu: ");
        String nomeJutsu = scanner.nextLine();

        System.out.print("Criador: ");
        String criador = scanner.nextLine();

        JutsuProibidoCriador jutsu = new JutsuProibidoCriador(nomeJutsu, criador);
        jutsu.mostrarInfo();

        scanner.close();
    }
}
