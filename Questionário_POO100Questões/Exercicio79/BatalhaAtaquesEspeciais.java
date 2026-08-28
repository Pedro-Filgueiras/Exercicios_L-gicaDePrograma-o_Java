package Questionário_POO100Questões.Exercicio79;

import java.util.ArrayList;

public class BatalhaAtaquesEspeciais {

    private String nomeBatalha;

    private ArrayList<String> ataques = new ArrayList<>();

    public BatalhaAtaquesEspeciais(String nomeBatalha) {
        this.nomeBatalha = nomeBatalha;
    }

    public void adicionarAtaque(String valor) {
        ataques.add(valor);
    }

    public void mostrarAtaques() {
        System.out.println("Ataques especiais na batalha " + nomeBatalha + ": " + String.join(", ", ataques));
    }
}
