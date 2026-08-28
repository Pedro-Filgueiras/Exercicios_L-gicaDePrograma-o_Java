package Questionário_POO100Questões.Exercicio69;

import java.util.ArrayList;

public class AldeiaClas {

    private String nomeAldeia;

    private ArrayList<String> clas = new ArrayList<>();

    public AldeiaClas(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarCla(String valor) {
        clas.add(valor);
    }

    public void mostrarClas() {
        System.out.println("Clãs de " + nomeAldeia + ": " + String.join(", ", clas));
    }
}
