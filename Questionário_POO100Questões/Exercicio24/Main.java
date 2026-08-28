package Questionário_POO100Questões.Exercicio24;

public class Main {
    public static void main(String[] args) {
        Sensei[] senseis = { new Kakashi(), new Jiraiya(), new Orochimaru() };
        for (Sensei s : senseis) {
            s.ensinar();
        }
    }
}
