package com.wakanda.desafiosimples.funcionario.api;

import com.wakanda.desafiosimples.funcionario.domain.Funcionario;

import java.math.BigDecimal;

public record FuncionarioResponse(
        Long id,
        String nome,
        String designacao,
        BigDecimal salario,
        String telefone,
        String endereco) {

    static FuncionarioResponse de(Funcionario funcionario) {
        return new FuncionarioResponse(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getDesignacao(),
                funcionario.getSalario(),
                funcionario.getTelefone(),
                funcionario.getEndereco());
    }
}
