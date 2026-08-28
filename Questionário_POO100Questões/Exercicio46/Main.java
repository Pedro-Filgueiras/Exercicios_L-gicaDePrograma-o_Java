package Questionário_POO100Questões.Exercicio46;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Participante 1: ");
        String p1 = scanner.nextLine();

        System.out.print("Participante 2: ");
        String p2 = scanner.nextLine();

        System.out.print("Resultado: ");
        String resultado = scanner.nextLine();

        Batalha batalha = new Batalha(p1, p2, resultado);
        batalha.mostrarResultado();

        scanner.close();
    }
}
