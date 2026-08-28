package Questionário_POO100Questões.Exercicio41;

public class NinjaRank {
    private String nome;
    private RankNinja rank;

    public NinjaRank(String nome, RankNinja rank) {
        this.nome = nome;
        this.rank = rank;
    }

    public void mostrarRank() {
        System.out.println("Ninja " + nome + " tem o rank: " + rank);
    }
}
