package main.java.application.usecase;

import main.java.application.dto.LancheDTO;
import main.java.application.dto.PedidoDTO;
import main.java.domain.entity.Lanche;
import main.java.domain.entity.Pedido;
import main.java.domain.repository.LancheRepository;
import main.java.domain.repository.PedidoRepository;

import java.util.List;
import java.util.stream.Collectors;
public class CriarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final LancheRepository lancheRepository;

    public CriarPedidoUseCase(PedidoRepository pedidoRepository, LancheRepository lancheRepository) {
        this.pedidoRepository = pedidoRepository;
        this.lancheRepository = lancheRepository;
    }

    public PedidoDTO executar(List<String> nomesLanches) {
        Pedido pedido = new Pedido();
        List<Lanche> cardapio = lancheRepository.listarTodos();

        adicionarLanchesAoPedido(pedido, nomesLanches, cardapio);
        pedidoRepository.salvar(pedido);

        return construirPedidoDTO(pedido);
    }

    private void adicionarLanchesAoPedido(Pedido pedido, List<String> nomesLanches, List<Lanche> cardapio) {
        for (String nome : nomesLanches) {
            Lanche lanche = buscarLancheNoCardapio(nome, cardapio);
            pedido.adicionarLanche(lanche);
        }
    }

    private Lanche buscarLancheNoCardapio(String nome, List<Lanche> cardapio) {
        return cardapio.stream()
                .filter(l -> l.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Lanche não encontrado: " + nome));
    }

    private PedidoDTO construirPedidoDTO(Pedido pedido) {
        List<LancheDTO> lancheDTOs = pedido.getLanches().stream()
                .map(l -> new LancheDTO(l.getNome(), l.getPreco(), l.isDisponivel()))
                .collect(Collectors.toList());

        return new PedidoDTO(lancheDTOs, pedido.getValorTotal(), pedido.getStatus());
    }
}
