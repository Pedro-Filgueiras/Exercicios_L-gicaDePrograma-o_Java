package Questionário_POO100Questões.Exercicio21;

public class Main {
    public static void main(String[] args) {
        Ninja[] ninjas = { new Naruto(), new Sasuke(), new Sakura() };
        for (Ninja n : ninjas) {
            n.atacar();
        }
    }
}
