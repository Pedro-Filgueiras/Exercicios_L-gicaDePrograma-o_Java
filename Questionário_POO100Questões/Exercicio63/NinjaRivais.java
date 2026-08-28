package Questionário_POO100Questões.Exercicio63;

import java.util.ArrayList;

public class NinjaRivais {

    private String nome;

    private ArrayList<String> rivais = new ArrayList<>();

    public NinjaRivais(String nome) {
        this.nome = nome;
    }

    public void adicionarRival(String valor) {
        rivais.add(valor);
    }

    public void mostrarRivais() {
        System.out.println("Rivais de " + nome + ": " + String.join(", ", rivais));
    }
}
