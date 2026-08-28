package Questionário_POO100Questões.Exercicio48;

public class AldeiaInfo {
    private String nome;
    private String lider;
    private int ninjas;

    public AldeiaInfo(String nome, String lider, int ninjas) {
        this.nome = nome;
        this.lider = lider;
        this.ninjas = ninjas;
    }

    public void mostrarInfo() {
        System.out.println("Aldeia: " + nome);
        System.out.println("Líder: " + lider);
        System.out.println("Quantidade de ninjas: " + ninjas);
    }
}
