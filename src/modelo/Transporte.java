package modelo;

import java.util.Date;


public class Transporte {
    private int id;
    private Date data;
    private String origem;
    private String destino;
    private String tipo;      // opcional 
    private Armazem armazem;
    private Produto produto;
    private Agente agente;

    // ------------------ Construtor principal (com tipo) ------------------
    public Transporte(int id, Date data, String origem, String destino, String tipo,
                      Armazem armazem, Produto produto, Agente agente) {
        this.id = id;
        this.data = (data != null) ? data : new Date();
        this.origem = origem;
        this.destino = destino;
        this.tipo = tipo;
        this.armazem = armazem;
        this.produto = produto;
        this.agente = agente;
    }

    // ------------------ Construtor compatível ------------------
    
    
    public Transporte(int id, Date data, String origem, String destino,
                      Armazem armazem, Produto produto, Agente agente) {
       
        this(id, data, origem, destino, null, armazem, produto, agente);
    }

    // ------------------ Construtor simples usado em testes: new Transporte(1, "Caminhão") ------------------
    public Transporte(int id, String tipo) {
        this.id = id;
        this.tipo = tipo;
        this.data = new Date();
    }

    // ------------------ Construtor usado quando só se tem origem/destino/produto/agente/armazem ------------------
    
    public Transporte(String origem, String destino, Produto produto, Agente agente, Armazem armazem) {
        this((int) (Math.random() * 100000), new Date(), origem, destino, null, armazem, produto, agente);
    }

    // ------------------ Construtor padrão ------------------
    public Transporte() {
        this.data = new Date();
    }

    // ------------------ Getters / Setters ------------------
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Armazem getArmazem() { return armazem; }
    public void setArmazem(Armazem armazem) { this.armazem = armazem; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public Agente getAgente() { return agente; }
    public void setAgente(Agente agente) { this.agente = agente; }

    // ------------------ Métodos utilitários ------------------
    @Override
    public String toString() {
        return "Transporte{" +
               "id=" + id +
               ", tipo=" + (tipo != null ? tipo : "N/A") +
               ", origem='" + origem + '\'' +
               ", destino='" + destino + '\'' +
               ", produto=" + (produto != null ? produto.getNome() : "N/A") +
               ", agente=" + (agente != null ? agente.getNome() : "N/A") +
               ", armazem=" + (armazem != null && armazem.getCidade() != null ? armazem.getCidade().getNome() : "N/A") +
               '}';
    }
}
