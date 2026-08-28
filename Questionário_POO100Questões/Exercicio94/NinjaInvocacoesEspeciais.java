package Questionário_POO100Questões.Exercicio94;

import java.util.ArrayList;

public class NinjaInvocacoesEspeciais {

    private String nome;

    private ArrayList<String> invocacoes = new ArrayList<>();

    public NinjaInvocacoesEspeciais(String nome) {
        this.nome = nome;
    }

    public void adicionarInvocacao(String valor) {
        invocacoes.add(valor);
    }

    public void mostrarInvocacoes() {
        System.out.println("Invocações especiais de " + nome + ": " + String.join(", ", invocacoes));
    }
}
