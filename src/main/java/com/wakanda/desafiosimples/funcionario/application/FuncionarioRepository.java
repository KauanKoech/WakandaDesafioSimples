package com.wakanda.desafiosimples.funcionario.application;

import com.wakanda.desafiosimples.funcionario.domain.Funcionario;

import java.util.List;
import java.util.Optional;

public interface FuncionarioRepository {
    Funcionario save(Funcionario funcionario);
    Optional<Funcionario> findById(Long id);
    List<Funcionario> findAll();
    void deleteById(Long id);
}
