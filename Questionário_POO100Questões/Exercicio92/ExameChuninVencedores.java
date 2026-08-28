package Questionário_POO100Questões.Exercicio92;

import java.util.ArrayList;

public class ExameChuninVencedores {

    private ArrayList<String> vencedores = new ArrayList<>();

    public void adicionarVencedor(String valor) {
        vencedores.add(valor);
    }

    public void mostrarVencedores() {
        System.out.println("Vencedores do Exame Chunin: " + String.join(", ", vencedores));
    }
}
