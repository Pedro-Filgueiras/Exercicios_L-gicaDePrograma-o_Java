package Questionário_POO100Questões.Exercicio71;

import java.util.ArrayList;

public class AldeiaJutsusLendarios {

    private String nomeAldeia;

    private ArrayList<String> jutsus = new ArrayList<>();

    public AldeiaJutsusLendarios(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarJutsu(String valor) {
        jutsus.add(valor);
    }

    public void mostrarJutsus() {
        System.out.println("Jutsus lendários de " + nomeAldeia + ": " + String.join(", ", jutsus));
    }
}
