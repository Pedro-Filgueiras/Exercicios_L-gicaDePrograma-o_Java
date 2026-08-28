package Questionário_POO100Questões.Exercicio04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Sensei sensei = new Sensei();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        
        sensei.setNome(nome);
        sensei.setEspecialidade(especialidade);

        scanner.close();
    }
}
