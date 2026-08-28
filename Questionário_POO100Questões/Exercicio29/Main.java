package Questionário_POO100Questões.Exercicio29;

public class Main {
    public static void main(String[] args) {
        Treinavel[] senseis = { new Kakashi(), new Jiraiya() };
        for (Treinavel s : senseis) {
            s.treinar();
        }
    }
}
