package Questionário_POO100Questões.Exercicio28;

public class Main {
    public static void main(String[] args) {
        Realizavel[] missoes = { new MissaoD(), new MissaoS() };
        for (Realizavel m : missoes) {
            m.realizar();
        }
    }
}
