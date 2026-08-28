package Questionário_POO100Questões.Exercicio35;

public class SenseiAvaliado implements Avaliavel {
    private String nome;
    private int nota;

    public SenseiAvaliado(String nome, int nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public void avaliarSensei() {
        System.out.println("Sensei " + nome + " recebeu nota: " + nota);
    }
}
