package Questionário_POO100Questões.Exercicio27;

public class Main {
    public static void main(String[] args) {
        Ninja[] ninjas = { new Naruto(), new Sasuke() };
        for (Ninja n : ninjas) {
            n.atacar();
        }
    }
}
