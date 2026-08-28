package Questionário_POO100Questões.Exercicio100;

import java.util.ArrayList;

public class AliancaContraKaguya {
    private ArrayList<String> clas = new ArrayList<>();
    private ArrayList<String> aldeias = new ArrayList<>();

    public void adicionarCla(String cla) {
        clas.add(cla);
    }

    public void adicionarAldeia(String aldeia) {
        aldeias.add(aldeia);
    }

    public void mostrarAlianca() {
        System.out.println("Clãs que formaram a aliança contra Kaguya: " + String.join(", ", clas));
        System.out.println("Aldeias que formaram a aliança contra Kaguya: " + String.join(", ", aldeias));
    }
}
