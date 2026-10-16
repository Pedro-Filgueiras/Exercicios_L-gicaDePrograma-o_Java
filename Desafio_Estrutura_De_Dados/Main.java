// ============================================================
// Node: só precisa de um ID numérico único
// ============================================================
class Node {
    private int id;

    public Node(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Node{id=" + id + "}";
    }
}

// ============================================================
// MinhaArrayList: a SUA versão de ArrayList.
// Por dentro é só um array comum + um contador. Quando o array
// enche, criamos outro maior e copiamos tudo (isso é o "dinâmico").
// ============================================================
class MinhaArrayList {
    private Node[] dados;
    private int tamanho; // quantos elementos existem de verdade

    public MinhaArrayList() {
        dados = new Node[4]; // capacidade inicial pequena
        tamanho = 0;
    }

    // ---------- operações básicas de uma lista ----------

    public int tamanho() {
        return tamanho;
    }

    public void adicionar(Node node) {
        if (tamanho == dados.length) {
            crescer();
        }
        dados[tamanho] = node;
        tamanho++;
    }

    public Node obter(int indice) {
        verificarIndice(indice);
        return dados[indice];
    }

    public void removerNoIndice(int indice) {
        verificarIndice(indice);
        // puxa todo mundo depois do índice uma casa para a esquerda
        for (int i = indice; i < tamanho - 1; i++) {
            dados[i] = dados[i + 1];
        }
        dados[tamanho - 1] = null;
        tamanho--;
    }

    // ---------- auxiliares privados ----------

    private void crescer() {
        Node[] novo = new Node[dados.length * 2];
        for (int i = 0; i < tamanho; i++) {
            novo[i] = dados[i];
        }
        dados = novo;
        System.out.println("  (MinhaArrayList cresceu para " + dados.length + " posições)");
    }

    private void verificarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice " + indice + " inválido. Tamanho: " + tamanho);
        }
    }

    @Override
    public String toString() {
        String s = "[";
        for (int i = 0; i < tamanho; i++) {
            s += dados[i];
            if (i < tamanho - 1) s += ", ";
        }
        return s + "]";
    }
}

// ============================================================
// CRUD usando a MinhaArrayList
// ============================================================
class CrudLista {
    private MinhaArrayList lista = new MinhaArrayList();

    private int indiceDoId(int id) {
        for (int i = 0; i < lista.tamanho(); i++) {
            if (lista.obter(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }

    // CREATE
    public boolean criar(int id) {
        if (indiceDoId(id) != -1) {
            System.out.println("[Lista] ID " + id + " já existe.");
            return false;
        }
        lista.adicionar(new Node(id));
        return true;
    }

    // READ (um)
    public Node ler(int id) {
        int i = indiceDoId(id);
        return i == -1 ? null : lista.obter(i);
    }

    // READ (todos)
    public void listarTodos() {
        System.out.println(lista);
    }

    // UPDATE
    public boolean atualizar(int idAntigo, int idNovo) {
        int i = indiceDoId(idAntigo);
        if (i == -1) {
            System.out.println("[Lista] ID " + idAntigo + " não encontrado.");
            return false;
        }
        if (idAntigo != idNovo && indiceDoId(idNovo) != -1) {
            System.out.println("[Lista] ID " + idNovo + " já está em uso.");
            return false;
        }
        lista.obter(i).setId(idNovo);
        return true;
    }

    // DELETE
    public boolean deletar(int id) {
        int i = indiceDoId(id);
        if (i == -1) {
            System.out.println("[Lista] ID " + id + " não encontrado.");
            return false;
        }
        lista.removerNoIndice(i);
        return true;
    }
}

// ============================================================
// CRUD usando Array puro (tamanho FIXO: se encher, recusa)
// ============================================================
class CrudArray {
    private Node[] nodes;
    private int quantidade = 0;

    public CrudArray(int capacidade) {
        nodes = new Node[capacidade];
    }

    private int indiceDoId(int id) {
        for (int i = 0; i < quantidade; i++) {
            if (nodes[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    // CREATE
    public boolean criar(int id) {
        if (quantidade == nodes.length) {
            System.out.println("[Array] Cheio! Não cabe o ID " + id + ".");
            return false;
        }
        if (indiceDoId(id) != -1) {
            System.out.println("[Array] ID " + id + " já existe.");
            return false;
        }
        nodes[quantidade] = new Node(id);
        quantidade++;
        return true;
    }

    // READ (um)
    public Node ler(int id) {
        int i = indiceDoId(id);
        return i == -1 ? null : nodes[i];
    }

    // READ (todos)
    public void listarTodos() {
        String s = "[";
        for (int i = 0; i < quantidade; i++) {
            s += nodes[i];
            if (i < quantidade - 1) s += ", ";
        }
        System.out.println(s + "]  (" + quantidade + "/" + nodes.length + " posições usadas)");
    }

    // UPDATE
    public boolean atualizar(int idAntigo, int idNovo) {
        int i = indiceDoId(idAntigo);
        if (i == -1) {
            System.out.println("[Array] ID " + idAntigo + " não encontrado.");
            return false;
        }
        if (idAntigo != idNovo && indiceDoId(idNovo) != -1) {
            System.out.println("[Array] ID " + idNovo + " já está em uso.");
            return false;
        }
        nodes[i].setId(idNovo);
        return true;
    }

    // DELETE
    public boolean deletar(int id) {
        int i = indiceDoId(id);
        if (i == -1) {
            System.out.println("[Array] ID " + id + " não encontrado.");
            return false;
        }
        for (int j = i; j < quantidade - 1; j++) {
            nodes[j] = nodes[j + 1];
        }
        nodes[quantidade - 1] = null;
        quantidade--;
        return true;
    }
}

// ============================================================
// Testes
// ============================================================
public class Main {
    public static void main(String[] args) {
        System.out.println("===== MinhaArrayList =====");
        CrudLista lista = new CrudLista();
        for (int id = 1; id <= 6; id++) {
            lista.criar(id);                   // passa de 4 -> lista cresce
        }
        lista.criar(2);                        // duplicado -> recusado
        lista.listarTodos();
        System.out.println("ler(2): " + lista.ler(2));
        lista.atualizar(2, 20);
        lista.atualizar(1, 3);                 // 3 já existe -> recusado
        lista.deletar(1);
        lista.deletar(99);                     // não existe
        lista.listarTodos();

        System.out.println("\n===== Array (fixo, capacidade 3) =====");
        CrudArray array = new CrudArray(3);
        array.criar(1);
        array.criar(2);
        array.criar(3);
        array.criar(4);                        // cheio -> recusado
        array.listarTodos();
        System.out.println("ler(2): " + array.ler(2));
        array.atualizar(2, 20);
        array.deletar(1);
        array.criar(4);                        // agora cabe
        array.listarTodos();
    }
}