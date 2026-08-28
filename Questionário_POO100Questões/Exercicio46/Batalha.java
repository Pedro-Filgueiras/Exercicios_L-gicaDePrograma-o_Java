package Questionário_POO100Questões.Exercicio46;

public class Batalha {
    private String participante1;
    private String participante2;
    private String resultado;

    public Batalha(String p1, String p2, String resultado) {
        this.participante1 = p1;
        this.participante2 = p2;
        this.resultado = resultado;
    }

    public void mostrarResultado() {
        System.out.println("Batalha: " + participante1 + " vs " + participante2);
        System.out.println("Resultado: " + resultado);
    }
}
