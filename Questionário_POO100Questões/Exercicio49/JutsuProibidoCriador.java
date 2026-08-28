package Questionário_POO100Questões.Exercicio49;

public class JutsuProibidoCriador {
    private String nomeJutsu;
    private String criador;

    public JutsuProibidoCriador(String nomeJutsu, String criador) {
        this.nomeJutsu = nomeJutsu;
        this.criador = criador;
    }

    public void mostrarInfo() {
        System.out.println("Jutsu proibido: " + nomeJutsu);
        System.out.println("Criador: " + criador);
    }
}
