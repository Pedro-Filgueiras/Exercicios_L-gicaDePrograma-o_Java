package Questionário_POO100Questões.Exercicio74;

import java.util.ArrayList;

public class AldeiaTecnicasProibidas {

    private String nomeAldeia;

    private ArrayList<String> tecnicas = new ArrayList<>();

    public AldeiaTecnicasProibidas(String nomeAldeia) {
        this.nomeAldeia = nomeAldeia;
    }

    public void adicionarTecnica(String valor) {
        tecnicas.add(valor);
    }

    public void mostrarTecnicas() {
        System.out.println("Técnicas proibidas de " + nomeAldeia + ": " + String.join(", ", tecnicas));
    }
}
