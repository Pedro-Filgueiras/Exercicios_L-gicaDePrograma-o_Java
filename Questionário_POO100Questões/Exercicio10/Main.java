package Questionário_POO100Questões.Exercicio10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        JutsuProibido jutsu = new JutsuProibido();

        System.out.print("Nome do Jutsu Proibido: ");
        String nome = scanner.nextLine();
        jutsu.setNome(nome);

        System.out.print("Nível de Perigo: ");
        int nivel = scanner.nextInt();
        scanner.nextLine();
        jutsu.setNivelPerigo(nivel);

        System.out.println("Nome do Jutsu Proibido: " + jutsu.getNome());
        System.out.println("Nível de Perigo: " + jutsu.getNivelPerigo());

        scanner.close();
    }
}
