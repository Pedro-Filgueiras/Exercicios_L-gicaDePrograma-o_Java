package Questionário_POO100Questões.Exercicio96;

import java.util.ArrayList;

public class MissaoTecnicasFuga {

    private String nomeMissao;

    private ArrayList<String> tecnicas = new ArrayList<>();

    public MissaoTecnicasFuga(String nomeMissao) {
        this.nomeMissao = nomeMissao;
    }

    public void adicionarTecnica(String valor) {
        tecnicas.add(valor);
    }

    public void mostrarTecnicas() {
        System.out.println("Técnicas de fuga na missão " + nomeMissao + ": " + String.join(", ", tecnicas));
    }
}
