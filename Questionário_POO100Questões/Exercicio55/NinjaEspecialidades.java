package Questionário_POO100Questões.Exercicio55;

import java.util.ArrayList;

public class NinjaEspecialidades {

    private String nome;

    private ArrayList<String> especialidades = new ArrayList<>();

    public NinjaEspecialidades(String nome) {
        this.nome = nome;
    }

    public void adicionarEspecialidade(String valor) {
        especialidades.add(valor);
    }

    public void mostrarEspecialidades() {
        System.out.println("Especialidades de " + nome + ": " + String.join(", ", especialidades));
    }
}
