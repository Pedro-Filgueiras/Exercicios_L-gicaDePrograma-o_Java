package Questionário_POO100Questões.Exercicio90;

import java.util.ArrayList;

public class ClaJutsusProibidos {

    private String nomeCla;

    private ArrayList<String> jutsus = new ArrayList<>();

    public ClaJutsusProibidos(String nomeCla) {
        this.nomeCla = nomeCla;
    }

    public void adicionarJutsu(String valor) {
        jutsus.add(valor);
    }

    public void mostrarJutsus() {
        System.out.println("Jutsus proibidos do clã " + nomeCla + ": " + String.join(", ", jutsus));
    }
}
