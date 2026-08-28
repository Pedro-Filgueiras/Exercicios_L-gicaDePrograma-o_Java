package Questionário_POO100Questões.Exercicio42;

import java.util.ArrayList;

public class Aldeia {

    private ArrayList<String> ninjas = new ArrayList<>();

    public void adicionarNinja(String valor) {
        ninjas.add(valor);
    }

    public void listarNinjas() {
        System.out.println("Ninjas da aldeia: " + String.join(", ", ninjas));
    }
}
