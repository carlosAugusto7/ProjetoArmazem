package modelo;

public class Agente {
    private int id;
    private String nome;
    private Transporte transporte;
    private Empresa empresa;

    public Agente(int id, String nome, Transporte transporte, Empresa empresa) {
        this.id = id;
        this.nome = nome;
        this.transporte = transporte;
        this.empresa = empresa;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Transporte getTransporte() {
        return transporte;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTransporte(Transporte transporte) {
        this.transporte = transporte;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    @Override
    public String toString() {
        return "Agente [id=" + id + ", nome=" + nome + ", empresa=" + empresa.getNome() + "]";
    }
}
