package Questionário_POO100Questões.Exercicio51;

import java.util.ArrayList;

public class Torneio {

    private String nome;
    private ArrayList<String> times = new ArrayList<>();

    public Torneio(String nome) {
        this.nome = nome;
    }

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Torneio: " + nome);
        System.out.println("Times participantes: " + String.join(", ", times));
    }
}
