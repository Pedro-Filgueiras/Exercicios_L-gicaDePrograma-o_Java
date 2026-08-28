package Questionário_POO100Questões.Exercicio85;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Aldeia: ");
        String nomeAldeia = scanner.nextLine();

        AliancasAldeias obj = new AliancasAldeias(nomeAldeia);

        System.out.print("Quantos itens deseja adicionar? ");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Aldeia aliada " + i + ": ");
            String valor = scanner.nextLine();
            obj.adicionarAliada(valor);
        }

        obj.mostrarAliadas();

        scanner.close();
    }
}
