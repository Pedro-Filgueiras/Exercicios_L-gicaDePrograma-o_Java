package Questionário_POO100Questões.Exercicio33;

import java.util.ArrayList;

public class NinjaMulti implements MultiHabilidade {
    private String nome;
    private ArrayList<String> habilidades = new ArrayList<>();

    public NinjaMulti(String nome) {
        this.nome = nome;
    }

    public void addHabilidade(String habilidade) {
        habilidades.add(habilidade);
    }

    public void listarHabilidades() {
        System.out.print("Habilidades do ninja " + nome + ": ");
        System.out.println(String.join(", ", habilidades));
    }
}
