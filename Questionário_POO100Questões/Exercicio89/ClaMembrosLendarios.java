package Questionário_POO100Questões.Exercicio89;

import java.util.ArrayList;

public class ClaMembrosLendarios {

    private String nomeCla;

    private ArrayList<String> membros = new ArrayList<>();

    public ClaMembrosLendarios(String nomeCla) {
        this.nomeCla = nomeCla;
    }

    public void adicionarMembro(String valor) {
        membros.add(valor);
    }

    public void mostrarMembros() {
        System.out.println("Membros lendários do clã " + nomeCla + ": " + String.join(", ", membros));
    }
}
