package main.java.application.usecase;

import main.java.domain.entity.Pedido;
import main.java.domain.repository.PedidoRepository;

public class FinalizarPedidoUseCase {

    private final PedidoRepository pedidoRepository;

    public FinalizarPedidoUseCase(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public void executar(Pedido pedido) {
        pedido.finalizar();
    }
}
