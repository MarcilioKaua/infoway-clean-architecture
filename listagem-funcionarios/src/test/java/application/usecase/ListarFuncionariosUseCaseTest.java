package test.java.application.usecase;

import main.java.application.dto.FuncionarioDTO;
import main.java.application.usecase.ListarFuncionariosUseCase;
import main.java.domain.entity.Funcionario;
import main.java.domain.repository.FuncionarioRepository;
import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

public class ListarFuncionariosUseCaseTest {

    static class FakeFuncionarioRepository implements FuncionarioRepository {
        @Override
        public List<Funcionario> listarTodos() {
            return Arrays.asList(
                    new Funcionario("Alice", "Desenvolvedora", 5000.0),
                    new Funcionario("Mario", "Analista", 4000.0)
            );
        }
    }

    @Test
    public void deveListarFuncionariosComDTO() {
        FuncionarioRepository funcionarioRepository = new FakeFuncionarioRepository();
        ListarFuncionariosUseCase listarFuncionariosUseCase = new ListarFuncionariosUseCase(funcionarioRepository);

        List<FuncionarioDTO> funcionarioDTOS = listarFuncionariosUseCase.executar();

        assertNotNull(funcionarioDTOS);
        assertEquals(2, funcionarioDTOS.size());

        FuncionarioDTO primeiro = funcionarioDTOS.get(0);
        assertEquals("Alice", primeiro.getNome());
        assertEquals("Desenvolvedora", primeiro.getCargo());
        assertEquals(5000.0, primeiro.getSalario(), 0.01);
    }
}
