package main.java.domain.repository;

import main.java.domain.entity.Aluno;

public interface AlunoRepository {
    void salvar(Aluno aluno);
    Aluno buscarAlunoPorId(String id);
}
