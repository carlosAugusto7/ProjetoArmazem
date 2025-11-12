package modelo;

import java.util.List;
import java.util.ArrayList;

public class Cidade {
    private int id;
    private String nome;
    private Pais pais;
    private List<Armazem> armazens;
    private List<Produto> produtos;

    // Construtor usado no Main e no SistemaControle
    public Cidade(int id, String nome, Pais pais, List<Armazem> armazens, List<Produto> produtos) {
        this.id = id;
        this.nome = nome;
        this.pais = pais;
        this.armazens = (armazens != null) ? armazens : new ArrayList<>();
        this.produtos = (produtos != null) ? produtos : new ArrayList<>();
    }

    // Construtor alternativo simples (opcional)
    public Cidade(String nome, Pais pais) {
        this(0, nome, pais, new ArrayList<>(), new ArrayList<>());
    }

    // Getters / Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }

    public List<Armazem> getArmazens() { return armazens; }
    public void setArmazens(List<Armazem> armazens) { this.armazens = armazens; }

    public List<Produto> getProdutos() { return produtos; }
    public void setProdutos(List<Produto> produtos) { this.produtos = produtos; }

    @Override
    public String toString() {
        return "Cidade{id=" + id + ", nome=" + nome + ", pais=" + (pais != null ? pais.getNome() : "N/A") + "}";
    }
}
