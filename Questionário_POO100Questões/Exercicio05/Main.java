package Questionário_POO100Questões.Exercicio05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        Aldeia aldeia = new Aldeia();
        
        System.out.print("Aldeia: ");
        String nome = scanner.nextLine();
        aldeia.setNome(nome);
        System.out.print("Líder: ");
        String lider = scanner.nextLine();
        aldeia.setLider(lider);

    
        scanner.close();
    }
}
