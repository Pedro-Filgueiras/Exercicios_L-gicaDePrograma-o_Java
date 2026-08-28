package Questionário_POO100Questões.Exercicio32;

public class Main {
    public static void main(String[] args) {
        EspecialidadeAldeia[] aldeias = { new AldeiaFolha(), new AldeiaAreia(), new AldeiaNevoa() };
        for (EspecialidadeAldeia a : aldeias) {
            a.mostrarEspecialidade();
        }
    }
}
