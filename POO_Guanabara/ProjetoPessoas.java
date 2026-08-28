import Heranca.Pessoa;
import Heranca.Professor;
import Heranca.Aluno;
import Heranca.Funcionario;

public class ProjetoPessoas {
    public static void main(String[] args) {
        
        Pessoa p1 = new Pessoa();
        Aluno p2 = new Aluno();
        Professor p3 = new Professor();
        Funcionario p4 = new Funcionario();

        p1.setNome("Pedro");
        p2.setNome("Maria");
        p3.setNome("Cláudio");
        p4.setNome("Fabiana");


        p1.setSexo("M");
        p4.setSexo("F");
        p2.setIdade(18);

        p2.setCurso("Informática");
        p3.setSalario(2500.75f);
        p4.setSetor("Estoque");

        p3.ReceberAum(500.20f);
        System.out.println(p4.getTrabalhando());
        p4.mudaTrabalho();
        System.out.println(p4.getTrabalhando());
        p2.cancelarMatr();

        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println(p4.toString());
    }
}
