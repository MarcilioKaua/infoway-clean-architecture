package main.java.domain.repository;

import main.java.domain.entity.Pedido;
import java.util.List;

public interface PedidoRepository {
    void salvar(Pedido pedido);
    List<Pedido> listarTodos();
}
