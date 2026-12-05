package com.wakanda.desafiosimples.funcionario.application;

public class FuncionarioNaoEncontradoException extends RuntimeException {

    public FuncionarioNaoEncontradoException(Long id) {
        super("Funcionário não encontrado: " + id);
    }
}
