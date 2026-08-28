package Questionário_POO100Questões.Exercicio22;

public class Main {
    public static void main(String[] args) {
        Jutsu[] jutsus = { new KageBunshin(), new Katon(), new Suiton() };
        for (Jutsu j : jutsus) {
            j.executar();
        }
    }
}
