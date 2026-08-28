package Questionário_POO100Questões.Exercicio93;

import java.util.ArrayList;

public class AldeiaClasExtintos {

    private String nomeAldeia;

    private ArrayList<String> clasExtintos = new ArrayList<>();

    public AldeiaClasExtintos(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarClaExtinto(String valor) {
        clasExtintos.add(valor);
    }

    public void mostrarClasExtintos() {
        System.out.println("Clãs extintos de " + nomeAldeia + ": " + String.join(", ", clasExtintos));
    }
}
