package com.wakanda.desafiosimples.funcionario.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record FuncionarioRequest(
        @NotBlank String nome,
        @NotBlank String designacao,
        @NotNull @Positive BigDecimal salario,
        @NotBlank String telefone,
        @NotBlank String endereco) {
}
