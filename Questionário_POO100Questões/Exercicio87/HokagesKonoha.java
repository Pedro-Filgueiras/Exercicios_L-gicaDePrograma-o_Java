package Questionário_POO100Questões.Exercicio87;

import java.util.ArrayList;

public class HokagesKonoha {

    private ArrayList<String> hokages = new ArrayList<>();

    public void adicionarHokage(String valor) {
        hokages.add(valor);
    }

    public void mostrarHokages() {
        System.out.println("Hokages de Konoha: " + String.join(", ", hokages));
    }
}
