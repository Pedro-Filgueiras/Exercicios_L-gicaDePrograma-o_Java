package Questionário_POO100Questões.Exercicio99;

import java.util.ArrayList;

public class GuerraNinjaNinjas {

    private ArrayList<String> ninjas = new ArrayList<>();

    public void adicionarNinja(String valor) {
        ninjas.add(valor);
    }

    public void mostrarNinjas() {
        System.out.println("Ninjas que participaram da guerra ninja: " + String.join(", ", ninjas));
    }
}
