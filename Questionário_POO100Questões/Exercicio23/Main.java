package Questionário_POO100Questões.Exercicio23;

public class Main {
    public static void main(String[] args) {
        Missao[] missoes = { new MissaoD(), new MissaoS() };
        for (Missao m : missoes) {
            m.realizar();
        }
    }
}
