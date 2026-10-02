package Desafio_Sistema_De_Registro_Shinobi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ShinobiRepositorio {

    private List<Shinobi> shinobis = new ArrayList<>();

    public void adicionarShinobi(Shinobi ninja) {
        shinobis.add(ninja);
    }

    public List<Shinobi> listarShinobis() {
        return shinobis;
    }

    public Shinobi buscarPorId(long id) {
        for (Shinobi ninja : shinobis) {
            if (ninja.getId() == id) {
                return ninja;
            }
        }
        return null;
    }

    public List<Shinobi> buscarPorNome(String nome) {
        List<Shinobi> encontrados = new ArrayList<>();
        for (Shinobi ninja : shinobis) {
            if (ninja.getNome().toLowerCase().contains(nome.toLowerCase())) {
                encontrados.add(ninja);
            }
        }
        return encontrados;
    }

    public List<Shinobi> buscarPorEmail(String email) {
        List<Shinobi> encontrados = new ArrayList<>();
        for (Shinobi ninja : shinobis) {
            if (ninja.getEmail().equals(email)) {
                encontrados.add(ninja);
            }
        }
        return encontrados;
    }

    public List<Shinobi> buscarPorDataCadastro(LocalDate data) {
        List<Shinobi> encontrados = new ArrayList<>();
        for (Shinobi ninja : shinobis) {
            if (ninja.getDataCadastro().equals(data)) {
                encontrados.add(ninja);
            }
        }
        return encontrados;
    }

    public boolean editarShinobi(long id, String novoNome, String novoEmail, String novaSenha) {
        Shinobi ninja = buscarPorId(id);

        if (ninja == null) {
            return false;
        }

        ninja.setNome(novoNome);
        ninja.setEmail(novoEmail);
        ninja.setSenha(novaSenha);
        return true;
    }

    public boolean excluirShinobi(long id) {
        Shinobi ninja = buscarPorId(id);

        if (ninja == null) {
            return false;
        }

        shinobis.remove(ninja);
        return true;
    }
}
