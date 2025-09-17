package main.java.domain.entity;

import main.java.domain.enums.StatusPedido;
import main.java.domain.exception.LancheIndisponivelException;
import main.java.domain.exception.PedidoJaFinalizadoException;

import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private final List<Lanche> lanches;
    private double valorTotal;
    private StatusPedido status;

    public Pedido() {
        this.lanches = new ArrayList<>();
        this.valorTotal = 0.0;
        this.status = StatusPedido.ABERTO;
    }

    public List<Lanche> getLanches() { return lanches; }
    public double getValorTotal() { return valorTotal; }
    public StatusPedido getStatus() { return status; }

    public void adicionarLanche(Lanche lanche) {
        if (status == StatusPedido.FINALIZADO) {
            throw new PedidoJaFinalizadoException();
        }
        if (!lanche.isDisponivel()) {
            throw new LancheIndisponivelException(lanche.getNome());
        }
        lanches.add(lanche);
        valorTotal += lanche.getPreco();
    }

    public void finalizar() {
        if (status == StatusPedido.FINALIZADO) {
            throw new PedidoJaFinalizadoException();
        }
        this.status = StatusPedido.FINALIZADO;
    }
}
