package Questionário_POO100Questões.Exercicio61;

import java.util.ArrayList;

public class NinjaExames {

    private String nome;

    private ArrayList<String> exames = new ArrayList<>();

    public NinjaExames(String nome) {
        this.nome = nome;
    }

    public void adicionarExame(String valor) {
        exames.add(valor);
    }

    public void mostrarExames() {
        System.out.println("Exames de " + nome + ": " + String.join(", ", exames));
    }
}
