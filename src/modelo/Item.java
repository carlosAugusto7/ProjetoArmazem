package modelo;

public class Item {
    private int id;
    private String nome;
    private Long preco;
    private boolean situacao;
    private int qtd;
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getPreco() {
		return preco;
	}

	public void setPreco(Long preco) {
		this.preco = preco;
	}

	public boolean isSituacao() {
		return situacao;
	}

	public void setSituacao(boolean situacao) {
		this.situacao = situacao;
	}

	public int getQtd() {
		return qtd;
	}

	public void setQtd(int qtd) {
		this.qtd = qtd;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Item(int id, String nome, Long preco, boolean situacao, int qtd, Produto produto) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.situacao = situacao;
		this.qtd = qtd;
		this.produto = produto;
	}

	private Produto produto;

    public Item selecionarItem(int id) {
        return this;
    }
}
