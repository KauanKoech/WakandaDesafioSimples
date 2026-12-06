package com.wakanda.desafiosimples.funcionario.api;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record FuncionarioRequest(
        @NotBlank String nome,
        @NotBlank String designacao,
        @NotNull @PositiveOrZero
        @Schema(description = "Deve ser maior que zero", exclusiveMinimumValue = 0) BigDecimal salario,
        @NotBlank String telefone,
        @NotBlank String endereco) {
}
