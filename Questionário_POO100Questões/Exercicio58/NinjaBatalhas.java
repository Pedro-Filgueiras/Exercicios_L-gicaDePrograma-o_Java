package Questionário_POO100Questões.Exercicio58;

import java.util.ArrayList;

public class NinjaBatalhas {

    private String nome;

    private ArrayList<String> batalhas = new ArrayList<>();

    public NinjaBatalhas(String nome) {
        this.nome = nome;
    }

    public void adicionarBatalha(String valor) {
        batalhas.add(valor);
    }

    public void mostrarBatalhas() {
        System.out.println("Batalhas de " + nome + ": " + String.join(", ", batalhas));
    }
}
