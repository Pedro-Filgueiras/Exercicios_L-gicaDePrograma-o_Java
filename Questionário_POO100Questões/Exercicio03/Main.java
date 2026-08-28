package Questionário_POO100Questões.Exercicio03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Missao missao = new Missao();

        System.out.print("Missão: ");
        String objetivo = scanner.nextLine();
        missao.setDescricao(objetivo);
        System.out.print("Rank: ");
        char rank = scanner.nextLine().charAt(0);
        missao.setRank(rank);

        System.out.println(missao.getRank() + missao.getDescricao());

        scanner.close();
    }
}
