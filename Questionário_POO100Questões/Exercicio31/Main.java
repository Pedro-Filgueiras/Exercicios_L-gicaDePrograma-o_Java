package Questionário_POO100Questões.Exercicio31;

public class Main {
    public static void main(String[] args) {
        TimeNinja[] times = { new TimeSete(), new TimeDez() };
        for (TimeNinja t : times) {
            t.formarTime();
        }
    }
}
