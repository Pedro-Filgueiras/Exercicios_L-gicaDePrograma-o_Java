package Questionário_POO100Questões.Exercicio47;

import java.util.ArrayList;

public class TimeNinjaCompleto {
    private ArrayList<String> ninjas = new ArrayList<>();
    private String sensei;

    public TimeNinjaCompleto(String sensei) {
        this.sensei = sensei;
    }

    public void adicionarNinja(String nome) {
        ninjas.add(nome);
    }

    public void mostrarTime() {
        System.out.println("Time formado por: " + String.join(", ", ninjas));
        System.out.println("Sensei: " + sensei);
    }
}
