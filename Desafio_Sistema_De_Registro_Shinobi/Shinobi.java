package Desafio_Sistema_De_Registro_Shinobi;

import java.time.LocalDate;
import java.util.List;

public class Shinobi {
    
    private static long contador = 0;
    private long id;
    private String nome;
    private String email;
    private String senha;
    private LocalDate dataCadastro;
    private List<String> habilidades;
    
    public Shinobi(String nome, String email, String senha, List<String> habilidades){
        this.id = ++contador;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.habilidades = habilidades;
        this.dataCadastro = LocalDate.now();
    }



    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(List<String> habilidades) {
        this.habilidades = habilidades;
    }

    @Override
    public String toString(){
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email + " | Cadastro: " 
        + dataCadastro + " | Habilidades: " + habilidades;
    }
}
