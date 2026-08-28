package Questionário_POO100Questões.Exercicio65;

import java.util.ArrayList;

public class MedicoEspecialidades {

    private String nome;

    private ArrayList<String> especialidades = new ArrayList<>();

    public MedicoEspecialidades(String nome) {
        this.nome = nome;
    }

    public void adicionarEspecialidade(String valor) {
        especialidades.add(valor);
    }

    public void mostrarEspecialidades() {
        System.out.println("Especialidades médicas de " + nome + ": " + String.join(", ", especialidades));
    }
}
