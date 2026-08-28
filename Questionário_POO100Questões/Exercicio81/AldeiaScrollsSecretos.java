package Questionário_POO100Questões.Exercicio81;

import java.util.ArrayList;

public class AldeiaScrollsSecretos {

    private String nomeAldeia;

    private ArrayList<String> scrolls = new ArrayList<>();

    public AldeiaScrollsSecretos(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarScroll(String valor) {
        scrolls.add(valor);
    }

    public void mostrarScrolls() {
        System.out.println("Scrolls secretos de " + nomeAldeia + ": " + String.join(", ", scrolls));
    }
}
