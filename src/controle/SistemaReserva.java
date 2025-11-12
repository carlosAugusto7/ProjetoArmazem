package controle;

import modelo.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaReserva {
    private List<Produto> produtos;
    private List<Transporte> transportes;

    public SistemaReserva() {
        produtos = new ArrayList<>();
        transportes = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void adicionarTransporte(Transporte transporte) {
        transportes.add(transporte);
    }

    public void listarProdutos() {
        System.out.println("Produtos disponíveis:");
        for (Produto p : produtos) {
            System.out.println("- " + p.getNome());
        }
    }

    public void listarTransportes() {
        System.out.println("Transportes disponíveis:");
        for (Transporte t : transportes) {
            System.out.println("- " + t.getTipo());
        }
    }

    public void realizarReserva(Produto produto, Transporte transporte) {
        System.out.println("Reserva realizada para o produto: " + produto.getNome());
        System.out.println("Usando o transporte: " + transporte.getTipo());
    }
}
