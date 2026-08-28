package Questionário_POO100Questões.Exercicio55;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        NinjaEspecialidades obj = new NinjaEspecialidades(nome);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Especialidade " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarEspecialidade(valor);
        }

        obj.mostrarEspecialidades();

        scanner.close();
    }
}
