package Questionário_POO100Questões.Exercicio54;

import java.util.ArrayList;

public class NinjaHistorico {

    private String nome;

    private ArrayList<String> missoes = new ArrayList<>();

    public NinjaHistorico(String nome) {
        this.nome = nome;
    }

    public void adicionarMissao(String valor) {
        missoes.add(valor);
    }

    public void mostrarHistorico() {
        System.out.println("Histórico de missões de " + nome + ": " + String.join(", ", missoes));
    }
}
