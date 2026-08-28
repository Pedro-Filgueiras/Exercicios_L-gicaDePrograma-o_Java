package Questionário_POO100Questões.Exercicio38;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Time: ");
        String time = scanner.nextLine();

        System.out.print("Missão: ");
        String missao = scanner.nextLine();

        TimeMissaoRealizada tm = new TimeMissaoRealizada(time, missao);
        tm.realizarMissao();

        scanner.close();
    }
}
