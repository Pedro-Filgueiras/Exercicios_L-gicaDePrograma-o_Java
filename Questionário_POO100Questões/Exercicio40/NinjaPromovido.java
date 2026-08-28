package Questionário_POO100Questões.Exercicio40;

public class NinjaPromovido implements Promovivel {
    private String nome;
    private String cargoAnterior;
    private String novoCargo;

    public NinjaPromovido(String nome, String cargoAnterior, String novoCargo) {
        this.nome = nome;
        this.cargoAnterior = cargoAnterior;
        this.novoCargo = novoCargo;
    }

    public void promover() {
        System.out.println(nome + " promovido de " + cargoAnterior + " para " + novoCargo + "!");
    }
}
