package Questionário_POO100Questões.Exercicio25;

public class Main {
    public static void main(String[] args) {
        Aldeia[] aldeias = { new Konoha(), new Suna(), new Kiri() };
        for (Aldeia a : aldeias) {
            a.saudar();
        }
    }
}
