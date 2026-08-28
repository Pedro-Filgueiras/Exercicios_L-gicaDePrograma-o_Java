package Questionário_POO100Questões.Exercicio80;

import java.util.ArrayList;

public class AldeiaEventosEspeciais {

    private String nomeAldeia;

    private ArrayList<String> eventos = new ArrayList<>();

    public AldeiaEventosEspeciais(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarEvento(String valor) {
        eventos.add(valor);
    }

    public void mostrarEventos() {
        System.out.println("Eventos especiais em " + nomeAldeia + ": " + String.join(", ", eventos));
    }
}
