package Questionário_POO100Questões.Exercicio19;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        JutsuProibido obj = new JutsuProibido();

        System.out.print("Nome do Jutsu: ");
        String nome = scanner.nextLine();
        obj.setNome(nome);

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();
        obj.setTipo(tipo);

        System.out.print("Motivo da Proibição: ");
        String motivoProibicao = scanner.nextLine();
        obj.setMotivoProibicao(motivoProibicao);

        System.out.println("Nome do Jutsu: " + obj.getNome());
        System.out.println("Tipo: " + obj.getTipo());
        System.out.println("Motivo da Proibição: " + obj.getMotivoProibicao());

        scanner.close();
    }
}
