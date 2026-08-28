package Questionário_POO100Questões.Exercicio07;

import java.util.Scanner;

public class NinjaHyuga {
    
    private String nome;
    private String habilidadeEspecial;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getHabilidadeEspecial() {
        return habilidadeEspecial;
    }

    public void setHabilidadeEspecial(String habilidadeEspecial) {
        this.habilidadeEspecial = habilidadeEspecial;
    }


    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        NinjaHyuga ninja = new NinjaHyuga();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        ninja.setNome(nome);
        System.out.print("Habilidade Especial: ");
        String habilidade = scanner.nextLine();
        ninja.setHabilidadeEspecial(habilidade);

        System.out.println(ninja.getNome() + ninja.getHabilidadeEspecial());

        
        scanner.close();
    }
}
