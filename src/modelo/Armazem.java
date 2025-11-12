package modelo;

public class Armazem {
    private int id;
    private Cidade cidade;
    private Transporte transporte;

    public Armazem(int id, Cidade cidade, Transporte transporte) {
        this.id = id;
        this.cidade = cidade;
        this.transporte = transporte;
    }

    public int getId() {
        return id;
    }

    public Cidade getCidade() {
        return cidade;
    }

    public Transporte getTransporte() {
        return transporte;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }

    public void setTransporte(Transporte transporte) {
        this.transporte = transporte;
    }

    @Override
    public String toString() {
        return "Armazem [id=" + id + ", cidade=" + cidade.getNome() + "]";
    }
}
