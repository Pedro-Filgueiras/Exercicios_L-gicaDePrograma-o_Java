package Questionário_POO100Questões.Exercicio64;

import java.util.ArrayList;

public class TorneioAdversarios {

    private String nome;

    private ArrayList<String> adversarios = new ArrayList<>();

    public TorneioAdversarios(String nome) {
        this.nome = nome;
    }

    public void adicionarAdversario(String valor) {
        adversarios.add(valor);
    }

    public void mostrarAdversarios() {
        System.out.println("Adversários do " + nome + ": " + String.join(", ", adversarios));
    }
}
