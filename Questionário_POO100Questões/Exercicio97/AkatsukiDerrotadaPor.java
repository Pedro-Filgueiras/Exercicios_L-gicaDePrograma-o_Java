package Questionário_POO100Questões.Exercicio97;

import java.util.ArrayList;

public class AkatsukiDerrotadaPor {

    private ArrayList<String> times = new ArrayList<>();

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Times que derrotaram a Akatsuki: " + String.join(", ", times));
    }
}
