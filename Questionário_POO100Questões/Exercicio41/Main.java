package Questionário_POO100Questões.Exercicio41;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Rank (GENIN, CHUNIN, JOUNIN ou KAGE): ");
        String rankTexto = scanner.nextLine();
        RankNinja rank = RankNinja.valueOf(rankTexto.toUpperCase());

        NinjaRank ninja = new NinjaRank(nome, rank);
        ninja.mostrarRank();

        scanner.close();
    }
}
