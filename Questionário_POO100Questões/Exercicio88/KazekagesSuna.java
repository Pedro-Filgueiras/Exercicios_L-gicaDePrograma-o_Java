package Questionário_POO100Questões.Exercicio88;

import java.util.ArrayList;

public class KazekagesSuna {

    private ArrayList<String> kazekages = new ArrayList<>();

    public void adicionarKazekage(String valor) {
        kazekages.add(valor);
    }

    public void mostrarKazekages() {
        System.out.println("Kazekages de Suna: " + String.join(", ", kazekages));
    }
}
