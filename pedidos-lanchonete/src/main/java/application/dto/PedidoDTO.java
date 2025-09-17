package main.java.application.dto;

import main.java.domain.enums.StatusPedido;
import java.util.List;

public class PedidoDTO {
    private final List<LancheDTO> lanches;
    private final double valorTotal;
    private final StatusPedido status;

    public PedidoDTO(List<LancheDTO> lanches, double valorTotal, StatusPedido status) {
        this.lanches = lanches;
        this.valorTotal = valorTotal;
        this.status = status;
    }

    public List<LancheDTO> getLanches() {
        return lanches;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public StatusPedido getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Pedido: " + lanches.size() + " itens | Total: R$ " + valorTotal + " | Status: " + status;
    }
}
