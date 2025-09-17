package main.java.domain.repository;

import java.util.List;
import main.java.domain.entity.Funcionario;

public interface FuncionarioRepository {
    List<Funcionario> listarTodos();
}
