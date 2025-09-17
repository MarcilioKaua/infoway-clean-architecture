package main.java.application.usecase;

import main.java.domain.entity.Aluno;
import main.java.domain.repository.AlunoRepository;

public class CadastrarAlunoUseCase {

    private final AlunoRepository alunoRepository;

    public CadastrarAlunoUseCase(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public void executar(String id, String nome, String curso) {
        Aluno aluno = new Aluno(id, nome, curso);
        alunoRepository.salvar(aluno);
    }
}
