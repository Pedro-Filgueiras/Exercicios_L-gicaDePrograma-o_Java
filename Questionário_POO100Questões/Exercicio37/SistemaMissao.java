package Questionário_POO100Questões.Exercicio37;

import java.util.ArrayList;

public class SistemaMissao implements RegistroMissao {
    private ArrayList<String> missoes = new ArrayList<>();

    public void registrar(String descricao) {
        missoes.add(descricao);
    }

    public void consultar() {
        System.out.print("Missões registradas: ");
        System.out.println(String.join(", ", missoes));
    }
}
