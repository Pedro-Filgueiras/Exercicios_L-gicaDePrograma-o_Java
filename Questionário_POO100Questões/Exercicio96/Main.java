package Questionário_POO100Questões.Exercicio96;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Missão: ");
        String nomeMissao = scanner.nextLine();

        MissaoTecnicasFuga obj = new MissaoTecnicasFuga(nomeMissao);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Técnica " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarTecnica(valor);
        }

        obj.mostrarTecnicas();

        scanner.close();
    }
}
