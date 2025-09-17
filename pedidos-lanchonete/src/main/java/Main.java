package main.java;

import main.java.application.dto.PedidoDTO;
import main.java.application.usecase.CadastrarLancheUseCase;
import main.java.application.usecase.CriarPedidoUseCase;
import main.java.application.usecase.FinalizarPedidoUseCase;
import main.java.application.usecase.ListarLanchesUseCase;
import main.java.domain.repository.LancheRepository;
import main.java.domain.repository.PedidoRepository;
import main.java.infrastructure.repository.LancheRepositoryEmMemoria;
import main.java.infrastructure.repository.PedidoRepositoryEmMemoria;
import java.util.Arrays;

public class Main {
    private static LancheRepository lancheRepository;
    private static PedidoRepository pedidoRepository;
    private static CadastrarLancheUseCase cadastrarLanche;
    private static ListarLanchesUseCase listarLanches;
    private static CriarPedidoUseCase criarPedido;
    private static FinalizarPedidoUseCase finalizarPedido;

    public static void main(String[] args) {
        inicializarRepositorios();
        inicializarCasosDeUso();

        cadastrarLanchesIniciais();
        exibirCardapio();

        var pedido = criarNovoPedido();
        exibirPedido(pedido);

        finalizarPrimeiroPedido();
        exibirPedidosFinalizados();
    }

    private static void inicializarRepositorios() {
        lancheRepository = new LancheRepositoryEmMemoria();
        pedidoRepository = new PedidoRepositoryEmMemoria();
    }

    private static void inicializarCasosDeUso() {
        cadastrarLanche = new CadastrarLancheUseCase(lancheRepository);
        listarLanches = new ListarLanchesUseCase(lancheRepository);
        criarPedido = new CriarPedidoUseCase(pedidoRepository, lancheRepository);
        finalizarPedido = new FinalizarPedidoUseCase(pedidoRepository);
    }

    private static void cadastrarLanchesIniciais() {
        cadastrarLanche.executar("Hambúrguer", 15.0, true);
        cadastrarLanche.executar("Batata Frita", 8.0, true);
        cadastrarLanche.executar("Refrigerante", 6.0, false);
    }

    private static void exibirCardapio() {
        System.out.println("Cardápio:");
        listarLanches.executar().forEach(System.out::println);
    }

    private static PedidoDTO criarNovoPedido() {
        return criarPedido.executar(Arrays.asList("Hambúrguer", "Batata Frita"));
    }

    private static void exibirPedido(PedidoDTO pedido) {
        System.out.println("\nNovo pedido:");
        System.out.println(pedido);
    }

    private static void finalizarPrimeiroPedido() {
        var primeiroPedido = pedidoRepository.listarTodos().get(0);
        finalizarPedido.executar(primeiroPedido);
    }

    private static void exibirPedidosFinalizados() {
        var primeiroPedido = pedidoRepository.listarTodos().get(0);
        System.out.println("\nApós finalização:");
        System.out.println("Status: " + primeiroPedido.getStatus());
    }
}