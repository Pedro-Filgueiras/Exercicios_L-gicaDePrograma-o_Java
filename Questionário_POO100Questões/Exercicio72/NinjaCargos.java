package Questionário_POO100Questões.Exercicio72;

import java.util.ArrayList;

public class NinjaCargos {

    private String nome;

    private ArrayList<String> cargos = new ArrayList<>();

    public NinjaCargos(String nome) {
        this.nome = nome;
    }

    public void adicionarCargo(String valor) {
        cargos.add(valor);
    }

    public void mostrarCargos() {
        System.out.println("Cargos de " + nome + ": " + String.join(", ", cargos));
    }
}
