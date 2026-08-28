package Questionário_POO100Questões.Exercicio50;

public class ComparadorPoderNinja {
    private String ninja1;
    private int poder1;
    private String ninja2;
    private int poder2;

    public ComparadorPoderNinja(String ninja1, int poder1, String ninja2, int poder2) {
        this.ninja1 = ninja1;
        this.poder1 = poder1;
        this.ninja2 = ninja2;
        this.poder2 = poder2;
    }

    public void comparar() {
        if (poder1 > poder2)
            System.out.println(ninja1 + " é mais forte que " + ninja2);
        else if (poder2 > poder1)
            System.out.println(ninja2 + " é mais forte que " + ninja1);
        else
            System.out.println(ninja1 + " e " + ninja2 + " têm o mesmo poder");
    }
}
