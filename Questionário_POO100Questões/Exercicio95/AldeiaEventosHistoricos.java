package Questionário_POO100Questões.Exercicio95;

import java.util.ArrayList;

public class AldeiaEventosHistoricos {

    private String nomeAldeia;

    private ArrayList<String> eventos = new ArrayList<>();

    public AldeiaEventosHistoricos(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarEvento(String valor) {
        eventos.add(valor);
    }

    public void mostrarEventos() {
        System.out.println("Eventos históricos de " + nomeAldeia + ": " + String.join(", ", eventos));
    }
}
