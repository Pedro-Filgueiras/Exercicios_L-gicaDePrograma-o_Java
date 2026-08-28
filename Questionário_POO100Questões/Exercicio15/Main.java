package Questionário_POO100Questões.Exercicio15;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SenseiJounin obj = new SenseiJounin();

        System.out.print("Sensei: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        obj.setEspecialidade(especialidade);

        System.out.print("Aluno Favorito: ");
        String alunoFavorito = scanner.nextLine();
        obj.setAlunoFavorito(alunoFavorito);

        System.out.println("Sensei: " + obj.getNome());
        System.out.println("Especialidade: " + obj.getEspecialidade());
        System.out.println("Aluno Favorito: " + obj.getAlunoFavorito());

        scanner.close();
    }
}
