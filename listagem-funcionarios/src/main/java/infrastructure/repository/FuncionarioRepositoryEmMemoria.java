package main.java.infrastructure.repository;

import main.java.domain.entity.Funcionario;
import main.java.domain.repository.FuncionarioRepository;
import java.util.Arrays;
import java.util.List;

public class FuncionarioRepositoryEmMemoria implements FuncionarioRepository {


    @Override
    public List<Funcionario> listarTodos() {
        return Arrays.asList(
                new Funcionario("Maria", "Gerente", 8000.0),
                new Funcionario("João", "Desenvolvedor", 5000.0),
                new Funcionario("Ana", "Analista", 4500.0)
        );
    }
}
