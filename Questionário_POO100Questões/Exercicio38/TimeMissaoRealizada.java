package Questionário_POO100Questões.Exercicio38;

public class TimeMissaoRealizada implements TimeMissao {
    private String time;
    private String missao;

    public TimeMissaoRealizada(String time, String missao) {
        this.time = time;
        this.missao = missao;
    }

    public void realizarMissao() {
        System.out.println(time + " realizou a missão: " + missao);
    }
}
