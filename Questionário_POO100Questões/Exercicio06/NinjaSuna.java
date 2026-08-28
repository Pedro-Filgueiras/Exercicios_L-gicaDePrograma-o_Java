package Questionário_POO100Questões.Exercicio06;

public class NinjaSuna {
    private String nome;
    private String titulo;

    // Getters
    public String getNome() {
        return nome;
    }

    public String getTitulo() {
        return titulo;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public static void main(String[] args) {
        NinjaSuna gaara = new NinjaSuna();
        gaara.setNome("Gaara");
        gaara.setTitulo("Kazekage");

        System.out.println("Nome: " + gaara.getNome());
        System.out.println("Título: " + gaara.getTitulo());
    }
}