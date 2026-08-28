package Questionário_POO100Questões.Exercicio98;

import java.util.ArrayList;

public class GuerraNinjaSenseis {

    private ArrayList<String> senseis = new ArrayList<>();

    public void adicionarSensei(String valor) {
        senseis.add(valor);
    }

    public void mostrarSenseis() {
        System.out.println("Senseis que participaram da guerra ninja: " + String.join(", ", senseis));
    }
}
