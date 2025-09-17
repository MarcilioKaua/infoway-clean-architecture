package test.java.application.usecase;

import main.java.application.dto.PedidoDTO;
import main.java.application.usecase.CriarPedidoUseCase;
import main.java.domain.entity.Lanche;
import main.java.domain.entity.Pedido;
import main.java.domain.exception.LancheIndisponivelException;
import main.java.domain.repository.LancheRepository;
import main.java.domain.repository.PedidoRepository;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

public class CriarPedidoUseCaseTest {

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

    static class FakeLancheRepository implements LancheRepository {
        private final List<Lanche> lanches;

        FakeLancheRepository(List<Lanche> lanches) {
            this.lanches = lanches;
        }

        @Override
        public void salvar(Lanche lanche) { }

        @Override
        public List<Lanche> listarTodos() {
            return lanches;
        }
    }

    @Test
    public void deveCriarPedidoComLanchesDisponiveis() {
        FakePedidoRepository fakePedidoRepository = new FakePedidoRepository();
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository(Arrays.asList(
                new Lanche("X-Burger", 12.0, true),
                new Lanche("Suco", 5.0, true)
        ));
        CriarPedidoUseCase criarPedidoUseCase = new CriarPedidoUseCase(fakePedidoRepository, fakeLancheRepository);

        PedidoDTO pedido = criarPedidoUseCase.executar(List.of("X-Burger", "Suco"));

        assertEquals(17.0, pedido.getValorTotal(), 0.01);
        assertEquals(2, pedido.getLanches().size());
    }

    @Test
    public void naoDevePermitirLancheIndisponivel() {
        FakePedidoRepository fakePedidoRepository = new FakePedidoRepository();
        FakeLancheRepository fakeLancheRepository = new FakeLancheRepository(List.of(
                new Lanche("Milkshake", 10.0, false)
        ));
        CriarPedidoUseCase criarPedidoUseCase = new CriarPedidoUseCase(fakePedidoRepository, fakeLancheRepository);

        assertThrows(LancheIndisponivelException.class, () -> criarPedidoUseCase.executar(List.of("Milkshake")));
    }
}
