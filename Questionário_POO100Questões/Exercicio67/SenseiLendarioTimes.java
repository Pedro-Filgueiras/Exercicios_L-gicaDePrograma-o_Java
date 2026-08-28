package Questionário_POO100Questões.Exercicio67;

import java.util.ArrayList;

public class SenseiLendarioTimes {

    private String nome;

    private ArrayList<String> times = new ArrayList<>();

    public SenseiLendarioTimes(String nome) {
        this.nome = nome;
    }

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Times treinados por " + nome + ": " + String.join(", ", times));
    }
}
