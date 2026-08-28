package Questionário_POO100Questões.Exercicio39;

public class NinjaTitulado implements RecebeTitulo {
    private String nome;
    private String titulo;

    public NinjaTitulado(String nome, String titulo) {
        this.nome = nome;
        this.titulo = titulo;
    }

    public void concederTitulo() {
        System.out.println("Ninja " + nome + " recebeu o título: " + titulo);
    }
}
