package Questionário_POO100Questões.Exercicio36;

public class JutsuClassificado implements Classificavel {
    private String nome;
    private int poder;

    public JutsuClassificado(String nome, int poder) {
        this.nome = nome;
        this.poder = poder;
    }

    public void classificarPoder() {
        System.out.println("Jutsu " + nome + " classificado como poder " + poder + "!");
    }
}
