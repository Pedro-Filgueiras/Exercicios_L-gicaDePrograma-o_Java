package Questionário_POO100Questões.Exercicio85;

import java.util.ArrayList;

public class AliancasAldeias {

    private String nomeAldeia;

    private ArrayList<String> aliadas = new ArrayList<>();

    public AliancasAldeias(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarAliada(String valor) {
        aliadas.add(valor);
    }

    public void mostrarAliadas() {
        System.out.println("Aldeias aliadas de " + nomeAldeia + ": " + String.join(", ", aliadas));
    }
}
