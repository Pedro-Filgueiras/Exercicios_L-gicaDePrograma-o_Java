package Questionário_POO100Questões.Exercicio82;

import java.util.ArrayList;

public class MedicoTecnicasCura {

    private String nome;

    private ArrayList<String> tecnicas = new ArrayList<>();

    public MedicoTecnicasCura(String nome) {
        this.nome = nome;
    }

    public void adicionarTecnica(String valor) {
        tecnicas.add(valor);
    }

    public void mostrarTecnicas() {
        System.out.println("Técnicas de cura de " + nome + ": " + String.join(", ", tecnicas));
    }
}
