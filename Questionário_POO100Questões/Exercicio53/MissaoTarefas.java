package Questionário_POO100Questões.Exercicio53;

import java.util.ArrayList;

public class MissaoTarefas {

    private String descricao;
    private ArrayList<String> tarefas = new ArrayList<>();

    public MissaoTarefas(String descricao) {
        this.descricao = descricao;
    }

    public void adicionarTarefa(String valor) {
        tarefas.add(valor);
    }

    public void mostrarTarefas() {
        System.out.println("Missão: " + descricao);
        System.out.println("Tarefas: " + String.join(", ", tarefas));
    }
}
