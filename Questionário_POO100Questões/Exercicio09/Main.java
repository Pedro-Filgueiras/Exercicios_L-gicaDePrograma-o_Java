package Questionário_POO100Questões.Exercicio09;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MedicaNinja medica = new MedicaNinja();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        medica.setNome(nome);

        System.out.print("Nível Médico: ");
        int nivel = scanner.nextInt();
        scanner.nextLine();
        medica.setNivelMedico(nivel);

        System.out.println("Nome: " + medica.getNome());
        System.out.println("Nível Médico: " + medica.getNivelMedico());

        scanner.close();
    }
}
