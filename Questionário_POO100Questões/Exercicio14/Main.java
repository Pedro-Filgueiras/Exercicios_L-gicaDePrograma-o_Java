package Questionário_POO100Questões.Exercicio14;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MissaoMedica obj = new MissaoMedica();

        System.out.print("Missão: ");
        String descricao = scanner.nextLine();
        obj.setDescricao(descricao);

        System.out.print("Rank: ");
        char rank = scanner.nextLine().charAt(0);
        obj.setRank(rank);

        System.out.print("Nível de Dificuldade: ");
        int nivelDificuldade = scanner.nextInt();
        obj.setNivelDificuldade(nivelDificuldade);

        System.out.println("Missão: " + obj.getDescricao());
        System.out.println("Rank: " + obj.getRank());
        System.out.println("Nível de Dificuldade: " + obj.getNivelDificuldade());

        scanner.close();
    }
}
