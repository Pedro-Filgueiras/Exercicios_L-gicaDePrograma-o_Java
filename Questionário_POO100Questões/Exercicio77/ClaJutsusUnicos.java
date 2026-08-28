package Questionário_POO100Questões.Exercicio77;

import java.util.ArrayList;

public class ClaJutsusUnicos {

    private String nomeCla;

    private ArrayList<String> jutsus = new ArrayList<>();

    public ClaJutsusUnicos(String nomeCla) {
        this.nomeCla = nomeCla;
    }

    public void adicionarJutsu(String valor) {
        jutsus.add(valor);
    }

    public void mostrarJutsus() {
        System.out.println("Jutsus únicos do clã " + nomeCla + ": " + String.join(", ", jutsus));
    }
}
