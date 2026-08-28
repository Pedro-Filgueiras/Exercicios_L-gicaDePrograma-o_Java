package Questionário_POO100Questões.Exercicio44;

import java.util.ArrayList;

public class AldeiaSenseis {

    private ArrayList<String> senseis = new ArrayList<>();

    public void adicionarSensei(String valor) {
        senseis.add(valor);
    }

    public void listarSenseis() {
        System.out.println("Senseis da aldeia: " + String.join(", ", senseis));
    }
}
