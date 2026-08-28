package Questionário_POO100Questões.Exercicio43;

import java.util.ArrayList;

public class Missao {

    private ArrayList<String> participantes = new ArrayList<>();

    public void adicionarParticipante(String valor) {
        participantes.add(valor);
    }

    public void listarParticipantes() {
        System.out.println("Participantes da missão: " + String.join(", ", participantes));
    }
}
