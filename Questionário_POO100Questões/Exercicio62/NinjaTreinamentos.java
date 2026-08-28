package Questionário_POO100Questões.Exercicio62;

import java.util.ArrayList;

public class NinjaTreinamentos {

    private String nome;

    private ArrayList<String> treinamentos = new ArrayList<>();

    public NinjaTreinamentos(String nome) {
        this.nome = nome;
    }

    public void adicionarTreinamento(String valor) {
        treinamentos.add(valor);
    }

    public void mostrarTreinamentos() {
        System.out.println("Treinamentos de " + nome + ": " + String.join(", ", treinamentos));
    }
}
