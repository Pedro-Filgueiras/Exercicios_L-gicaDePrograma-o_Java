package Questionário_POO100Questões.Exercicio08;

import java.util.Scanner;

public class Estrategista {
    
    private String nome;
    private int nivelEstrategia;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivelEstrategia() {
        return nivelEstrategia;
    }

    public void setNivelEstrategia(int nivelEstrategia) {
        this.nivelEstrategia = nivelEstrategia;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Estrategista ninja = new Estrategista();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        ninja.setNome(nome);
        System.out.print("Nível de Estratégia: ");
        int nivel = scanner.nextInt();
        scanner.nextLine();
        ninja.setNivelEstrategia(nivel);

        System.out.println(ninja.getNome() + ninja.getNivelEstrategia());

        scanner.close();
    }

}
