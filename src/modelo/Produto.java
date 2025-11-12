package modelo;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private boolean situacao;
    private String descricao;
    private Cidade cidade;

    // Construtor usado pelo SistemaControle: new Produto(nome, preco, descricao, cidade)
    public Produto(String nome, double preco, String descricao, Cidade cidade) {
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.cidade = cidade;
        this.situacao = true; // padrão
    }

    // Construtor com id (opcional)
    public Produto(int id, String nome, double preco, boolean situacao, String descricao, Cidade cidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.situacao = situacao;
        this.descricao = descricao;
        this.cidade = cidade;
    }

    // Getters / Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public boolean isSituacao() { return situacao; }
    public void setSituacao(boolean situacao) { this.situacao = situacao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Cidade getCidade() { return cidade; }
    public void setCidade(Cidade cidade) { this.cidade = cidade; }

    @Override
    public String toString() {
        return "Produto{nome=" + nome + ", preco=" + preco + ", cidade=" + (cidade != null ? cidade.getNome() : "N/A") + "}";
    }
}
