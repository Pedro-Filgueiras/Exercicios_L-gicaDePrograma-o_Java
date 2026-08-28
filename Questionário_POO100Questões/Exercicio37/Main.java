package Questionário_POO100Questões.Exercicio37;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SistemaMissao sistema = new SistemaMissao();

        System.out.print("Quantas missões deseja registrar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Missão " + i + ": ");
            String missao = scanner.nextLine();
            sistema.registrar(missao);
        }

        sistema.consultar();

        scanner.close();
    }
}
