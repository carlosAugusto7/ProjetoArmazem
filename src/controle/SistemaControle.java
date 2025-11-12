package controle;

import java.util.ArrayList;
import modelo.*;

public class SistemaControle {
    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Cidade> cidades = new ArrayList<>();
    private ArrayList<Transporte> transportes = new ArrayList<>();

    public Produto cadastrarProduto(String nome, double preco, String descricao, Cidade cidade) {
        Produto p = new Produto(nome, preco, descricao, cidade);
        produtos.add(p);
        return p;
    }

    public Cidade cadastrarCidade(String nome, String estado, Pais pais) {
        Cidade c = new Cidade(1, nome, pais, new ArrayList<>(), new ArrayList<>());
        cidades.add(c);
        return c;
    }

    public void cadastrarTransporte(String origem, String destino, Produto produto, Agente agente, Armazem armazem) {
        Transporte t = new Transporte(1, new java.util.Date(), origem, destino, armazem, produto, agente);
        transportes.add(t);
    }

    public void listarProdutos() {
        for (Produto p : produtos) {
            System.out.println(p.getNome() + " - R$ " + p.getPreco());
        }
    }

    public void listarTransportes() {
        for (Transporte t : transportes) {
            System.out.println(t.getOrigem() + " -> " + t.getDestino());
        }
    }

    // ✅ Getters para a tela acessar
    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public ArrayList<Transporte> getTransportes() {
        return transportes;
    }
}
