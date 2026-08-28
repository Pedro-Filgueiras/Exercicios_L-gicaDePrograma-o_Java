package Questionário_POO100Questões.Exercicio68;

import java.util.ArrayList;

public class AldeiaLideres {

    private String nomeAldeia;

    private ArrayList<String> lideres = new ArrayList<>();

    public AldeiaLideres(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarLider(String valor) {
        lideres.add(valor);
    }

    public void mostrarLideres() {
        System.out.println("Líderes da aldeia " + nomeAldeia + ": " + String.join(", ", lideres));
    }
}
