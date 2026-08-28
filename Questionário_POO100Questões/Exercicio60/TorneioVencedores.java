package Questionário_POO100Questões.Exercicio60;

import java.util.ArrayList;

public class TorneioVencedores {

    private String nome;

    private ArrayList<String> vencedores = new ArrayList<>();

    public TorneioVencedores(String nome) {
        this.nome = nome;
    }

    public void adicionarVencedor(String valor) {
        vencedores.add(valor);
    }

    public void mostrarVencedores() {
        System.out.println("Vencedores do " + nome + ": " + String.join(", ", vencedores));
    }
}
