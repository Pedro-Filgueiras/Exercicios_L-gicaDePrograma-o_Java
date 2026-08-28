package Questionário_POO100Questões.Exercicio66;

import java.util.ArrayList;

public class BatalhaJutsus {

    private String nomeBatalha;

    private ArrayList<String> jutsus = new ArrayList<>();

    public BatalhaJutsus(String nomeBatalha) {
        this.nomeBatalha = nomeBatalha;
    }

    public void adicionarJutsu(String valor) {
        jutsus.add(valor);
    }

    public void mostrarJutsus() {
        System.out.println("Jutsus usados na batalha " + nomeBatalha + ": " + String.join(", ", jutsus));
    }
}
