package Questionário_POO100Questões.Exercicio45;

import java.util.ArrayList;

public class NinjaJutsus {

    private ArrayList<String> jutsus = new ArrayList<>();

    public void aprenderJutsu(String valor) {
        jutsus.add(valor);
    }

    public void listarJutsus() {
        System.out.println("Jutsus do ninja: " + String.join(", ", jutsus));
    }
}
