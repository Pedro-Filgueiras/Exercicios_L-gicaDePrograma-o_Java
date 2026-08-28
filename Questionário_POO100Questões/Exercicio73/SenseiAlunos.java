package Questionário_POO100Questões.Exercicio73;

import java.util.ArrayList;

public class SenseiAlunos {

    private String nome;

    private ArrayList<String> alunos = new ArrayList<>();

    public SenseiAlunos(String nome) {
        this.nome = nome;
    }

    public void adicionarAluno(String valor) {
        alunos.add(valor);
    }

    public void mostrarAlunos() {
        System.out.println("Alunos treinados por " + nome + ": " + String.join(", ", alunos));
    }
}
