package modelo;

import java.util.List;

public class Pais { 
    private int id; 
    private String nome; 
    private List<Cidade> cidades; 
    
    // ✅ Construtor usado no Main
    public Pais(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // ✅ Construtor completo 
    public Pais(int id, String nome, List<Cidade> cidades) {
        this.id = id;
        this.nome = nome;
        this.cidades = cidades;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<Cidade> getCidades() { return cidades; }
    public void setCidades(List<Cidade> cidades) { this.cidades = cidades; }

    public String selecionarPais(String nome) {
        return nome; 
    } 
}
