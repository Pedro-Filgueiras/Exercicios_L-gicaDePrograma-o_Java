package Questionário_POO100Questões.Exercicio72;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        NinjaCargos obj = new NinjaCargos(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Cargo " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarCargo(valor);
        }

        obj.mostrarCargos();

        scanner.close();
    }
}
