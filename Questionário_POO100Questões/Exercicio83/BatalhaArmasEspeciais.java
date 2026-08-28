package Questionário_POO100Questões.Exercicio83;

import java.util.ArrayList;

public class BatalhaArmasEspeciais {

    private String nomeBatalha;

    private ArrayList<String> armas = new ArrayList<>();

    public BatalhaArmasEspeciais(String nomeBatalha) {
        this.nomeBatalha = nomeBatalha;
    }

    public void adicionarArma(String valor) {
        armas.add(valor);
    }

    public void mostrarArmas() {
        System.out.println("Armas especiais na batalha " + nomeBatalha + ": " + String.join(", ", armas));
    }
}
