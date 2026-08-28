package Questionário_POO100Questões.Exercicio26;

public class Main {
    public static void main(String[] args) {
        Executavel[] jutsus = { new Rasengan(), new Chidori() };
        for (Executavel j : jutsus) {
            j.executar();
        }
    }
}
