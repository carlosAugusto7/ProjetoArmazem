package modelo;

import java.util.List;

public class Empresa {
    private int id;
    private String nome;
    private String cnpj;
    private List<Agente> agentes;

    // ✅ Construtor usado no Main
    public Empresa(int id, String nome, String cnpj) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
    }

    // ✅ Construtor completo (se quiser usar futuramente)
    public Empresa(int id, String nome, String cnpj, List<Agente> agentes) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.agentes = agentes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public List<Agente> getAgentes() { return agentes; }
    public void setAgentes(List<Agente> agentes) { this.agentes = agentes; }

    public Empresa cadastrarEmpresa(Empresa empresa) {
        return empresa;
    }
}
