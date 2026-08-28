package Questionário_POO100Questões.Exercicio56;

import java.util.ArrayList;

public class NinjaTitulos {

    private String nome;

    private ArrayList<String> titulos = new ArrayList<>();

    public NinjaTitulos(String nome) {
        this.nome = nome;
    }

    public void adicionarTitulo(String valor) {
        titulos.add(valor);
    }

    public void mostrarTitulos() {
        System.out.println("Títulos de " + nome + ": " + String.join(", ", titulos));
    }
}
