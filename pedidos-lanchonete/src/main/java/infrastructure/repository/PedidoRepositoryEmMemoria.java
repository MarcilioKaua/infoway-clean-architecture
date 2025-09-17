package main.java.infrastructure.repository;

import main.java.domain.entity.Pedido;
import main.java.domain.repository.PedidoRepository;
import java.util.ArrayList;
import java.util.List;

public class PedidoRepositoryEmMemoria implements PedidoRepository {

    private final List<Pedido> pedidos = new ArrayList<>();

    @Override
    public void salvar(Pedido pedido) {
        pedidos.add(pedido);
    }

    @Override
    public List<Pedido> listarTodos() {
        return new ArrayList<>(pedidos);
    }
}
