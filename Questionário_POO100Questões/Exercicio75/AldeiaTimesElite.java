package Questionário_POO100Questões.Exercicio75;

import java.util.ArrayList;

public class AldeiaTimesElite {

    private String nomeAldeia;

    private ArrayList<String> times = new ArrayList<>();

    public AldeiaTimesElite(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Times de elite de " + nomeAldeia + ": " + String.join(", ", times));
    }
}
