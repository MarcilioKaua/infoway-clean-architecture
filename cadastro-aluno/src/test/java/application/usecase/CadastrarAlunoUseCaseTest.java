package test.java.application.usecase;

import main.java.application.usecase.CadastrarAlunoUseCase;
import main.java.domain.entity.Aluno;
import main.java.domain.repository.AlunoRepository;
import org.junit.Test;
import static org.junit.Assert.*;

public class CadastrarAlunoUseCaseTest {

    static class FakeAlunoRepository implements AlunoRepository {
        private Aluno aluno;

        @Override
        public void salvar(Aluno aluno) {
            this.aluno = aluno;
        }

        @Override
        public Aluno buscarAlunoPorId(String id) {
            if (aluno != null && aluno.getId().equals(id)) {
                return aluno;
            }
            return null;
        }
    }

    @Test
    public void deveCadastrarAlunoChamandoRepositorio() {
        FakeAlunoRepository repo = new FakeAlunoRepository();
        CadastrarAlunoUseCase useCase = new CadastrarAlunoUseCase(repo);

        useCase.executar("1", "Marcos", "Computação");

        Aluno salvo = repo.buscarAlunoPorId("1");

        assertNotNull("Aluno deveria ter sido salvo", salvo);
        assertEquals("1", salvo.getId());
        assertEquals("Marcos", salvo.getNome());
        assertEquals("Computação", salvo.getCurso());
    }
}
