package Questionário_POO100Questões.Exercicio78;

import java.util.ArrayList;

public class NinjaTransformacoes {

    private String nome;

    private ArrayList<String> transformacoes = new ArrayList<>();

    public NinjaTransformacoes(String nome) {
        this.nome = nome;
    }

    public void adicionarTransformacao(String valor) {
        transformacoes.add(valor);
    }

    public void mostrarTransformacoes() {
        System.out.println("Transformações de " + nome + ": " + String.join(", ", transformacoes));
    }
}
