package Questionário_POO100Questões.Exercicio84;

import java.util.ArrayList;

public class BatalhaChefesInvocados {

    private String nomeBatalha;

    private ArrayList<String> chefes = new ArrayList<>();

    public BatalhaChefesInvocados(String nomeBatalha) {
        this.nomeBatalha = nomeBatalha;
    }

    public void adicionarChefe(String valor) {
        chefes.add(valor);
    }

    public void mostrarChefes() {
        System.out.println("Chefes invocados na batalha " + nomeBatalha + ": " + String.join(", ", chefes));
    }
}
