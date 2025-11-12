package controle;

import modelo.*;
import view.TelaReserva;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        SistemaControle sistema = new SistemaControle();

        // Criando país e cidade
        Pais brasil = new Pais(1, "Brasil", new ArrayList<>());
        Cidade cidade = new Cidade(1, "Rio de Janeiro", brasil, new ArrayList<>(), new ArrayList<>());

        // Criando produtos
        Produto p1 = sistema.cadastrarProduto("Notebook", 3500, "Notebook Dell 17\"", cidade);
        Produto p2 = sistema.cadastrarProduto("Celular", 2500, "Samsung Galaxy S21", cidade);
        Produto p3 = sistema.cadastrarProduto("Computador", 5000, "PC Gamer com RTX 3060", cidade);

        // Criando transporte para o agente
        Transporte transporteAgente = new Transporte(1, "Caminhão");

        // Empresa e agente
        Empresa empresa = new Empresa(1, "Transporte Rápido", "123.456.789-00", new ArrayList<>());
        Agente agente = new Agente(1, "Carlos", transporteAgente, empresa);

        // Armazém
        Armazem armazem = new Armazem(1, cidade, transporteAgente);

        // Transportes
        sistema.cadastrarTransporte("Fortaleza", "São Paulo", p1, agente, armazem);
        sistema.cadastrarTransporte("Rio de Janeiro", "Recife", p2, agente, armazem);
        sistema.cadastrarTransporte("Curitiba", "Salvador", p3, agente, armazem);

        // Listando
        sistema.listarProdutos();
        sistema.listarTransportes();

        // ✅ Abrindo a interface gráfica (passando o sistema com dados)
        new TelaReserva(sistema);
    }
}
