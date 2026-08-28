package Questionário_POO100Questões.Exercicio13;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        JutsuAvancado obj = new JutsuAvancado();

        System.out.print("Nome do Jutsu: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();
        obj.setTipo(tipo);

        System.out.print("Nível: ");
        int nivel = scanner.nextInt();
        obj.setNivel(nivel);

        System.out.println("Nome do Jutsu: " + obj.getNome());
        System.out.println("Tipo: " + obj.getTipo());
        System.out.println("Nível: " + obj.getNivel());

        scanner.close();
    }
}
