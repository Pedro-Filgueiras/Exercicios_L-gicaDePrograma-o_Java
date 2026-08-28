package Questionário_POO100Questões.Exercicio70;

import java.util.ArrayList;

public class AldeiaExilados {

    private String nomeAldeia;

    private ArrayList<String> exilados = new ArrayList<>();

    public AldeiaExilados(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarExilado(String valor) {
        exilados.add(valor);
    }

    public void mostrarExilados() {
        System.out.println("Exilados de " + nomeAldeia + ": " + String.join(", ", exilados));
    }
}
