package test.java.application.usecase;

import main.java.application.usecase.FinalizarPedidoUseCase;
import main.java.domain.entity.Pedido;
import main.java.domain.enums.StatusPedido;
import main.java.domain.exception.PedidoJaFinalizadoException;
import main.java.domain.repository.PedidoRepository;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class FinalizarPedidoUseCaseTest {

    static class FakePedidoRepository implements PedidoRepository {
        private final List<Pedido> pedidos = new ArrayList<>();

        @Override
        public void salvar(Pedido pedido) {
            pedidos.add(pedido);
        }

        @Override
        public List<Pedido> listarTodos() {
            return pedidos;
        }
    }

    @Test
    public void deveFinalizarPedidoAberto() {
        FakePedidoRepository repo = new FakePedidoRepository();
        Pedido pedido = new Pedido();
        repo.salvar(pedido);

        FinalizarPedidoUseCase useCase = new FinalizarPedidoUseCase(repo);
        useCase.executar(pedido);

        assertEquals(StatusPedido.FINALIZADO, pedido.getStatus());
    }

    @Test
    public void naoDeveAlterarPedidoFinalizado() {
        FakePedidoRepository fakePedidoRepository = new FakePedidoRepository();
        Pedido pedido = new Pedido();
        pedido.finalizar();
        fakePedidoRepository.salvar(pedido);

        FinalizarPedidoUseCase finalizarPedidoUseCase = new FinalizarPedidoUseCase(fakePedidoRepository);

        assertThrows(PedidoJaFinalizadoException.class, () -> finalizarPedidoUseCase.executar(pedido));
    }
}
