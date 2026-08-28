package Questionário_POO100Questões.Exercicio76;

import java.util.ArrayList;

public class AkatsukiMembros {

    private ArrayList<String> membros = new ArrayList<>();

    public void adicionarMembro(String valor) {
        membros.add(valor);
    }

    public void mostrarMembros() {
        System.out.println("Membros da Akatsuki: " + String.join(", ", membros));
    }
}
