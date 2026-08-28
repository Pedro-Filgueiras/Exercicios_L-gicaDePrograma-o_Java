package Questionário_POO100Questões.Exercicio91;

import java.util.ArrayList;

public class ExameChuninTimes {

    private ArrayList<String> times = new ArrayList<>();

    public void adicionarTime(String valor) {
        times.add(valor);
    }

    public void mostrarTimes() {
        System.out.println("Times do Exame Chunin: " + String.join(", ", times));
    }
}
