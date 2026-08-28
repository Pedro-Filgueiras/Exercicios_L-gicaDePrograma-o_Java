package Questionário_POO100Questões.Exercicio52;

import java.util.ArrayList;

public class SenseiTimes {

    private String nome;

    private ArrayList<String> times = new ArrayList<>();

    public SenseiTimes(String nome) {
        this.nome = nome;
    }

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Sensei " + nome + " lidera os times: " + String.join(", ", times));
    }
}
