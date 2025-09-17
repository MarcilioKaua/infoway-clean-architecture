package main.java.infastructure.repository;

import main.java.domain.entity.Aluno;
import main.java.domain.repository.AlunoRepository;
import java.util.HashMap;
import java.util.Map;

public class AlunoRepositoryEmMemoria implements AlunoRepository {

    private final Map<String, Aluno> db = new HashMap<>();

    @Override
    public void salvar(Aluno aluno) {
        db.put(aluno.getId(), aluno);
    }

    @Override
    public Aluno buscarAlunoPorId(String id) {
        return db.get(id);
    }
}
