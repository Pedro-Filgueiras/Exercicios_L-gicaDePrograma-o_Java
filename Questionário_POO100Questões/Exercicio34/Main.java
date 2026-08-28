package Questionário_POO100Questões.Exercicio34;

public class Main {
    public static void main(String[] args) {
        StatusMissao[] status = { new MissaoCompleta(), new MissaoFracassada() };
        for (StatusMissao s : status) {
            s.exibirStatus();
        }
    }
}
