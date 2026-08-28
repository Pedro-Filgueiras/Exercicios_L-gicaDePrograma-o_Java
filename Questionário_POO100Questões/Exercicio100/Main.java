package Questionário_POO100Questões.Exercicio100;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AliancaContraKaguya alianca = new AliancaContraKaguya();

        System.out.print("Quantos clãs deseja adicionar? ");
        int quantidadeClas = scanner.nextInt();
        scanner.nextLine();
        for (int i = 1; i <= quantidadeClas; i++) {
            System.out.print("Clã " + i + ": ");
            String cla = scanner.nextLine();
            alianca.adicionarCla(cla);
        }

        System.out.print("Quantas aldeias deseja adicionar? ");
        int quantidadeAldeias = scanner.nextInt();
        scanner.nextLine();
        for (int i = 1; i <= quantidadeAldeias; i++) {
            System.out.print("Aldeia " + i + ": ");
            String aldeia = scanner.nextLine();
            alianca.adicionarAldeia(aldeia);
        }

        alianca.mostrarAlianca();

        scanner.close();
    }
}
