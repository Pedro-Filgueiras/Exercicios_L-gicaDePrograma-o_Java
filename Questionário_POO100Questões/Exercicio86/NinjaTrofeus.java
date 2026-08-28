package Questionário_POO100Questões.Exercicio86;

import java.util.ArrayList;

public class NinjaTrofeus {

    private String nome;

    private ArrayList<String> trofeus = new ArrayList<>();

    public NinjaTrofeus(String nome) {
        this.nome = nome;
    }

    public void adicionarTrofeu(String valor) {
        trofeus.add(valor);
    }

    public void mostrarTrofeus() {
        System.out.println("Troféus de " + nome + ": " + String.join(", ", trofeus));
    }
}
