package Questionário_POO100Questões.Exercicio30;

public class Main {
    public static void main(String[] args) {
        Aldeia[] aldeias = { new Konoha(), new Suna() };
        for (Aldeia a : aldeias) {
            a.ritual();
        }
    }
}
