package com.wakanda.desafiosimples.funcionario.api;

import com.wakanda.desafiosimples.funcionario.application.FuncionarioService;
import com.wakanda.desafiosimples.funcionario.domain.Funcionario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@Tag(name = "Funcionários", description = "Cadastro de funcionários")
@ApiResponse(responseCode = "500", description = "Erro inesperado",
        content = @Content(mediaType = "application/problem+json",
                schema = @Schema(implementation = ProblemDetail.class)))
public class FuncionarioController {

    private static final String PROBLEMA = "application/problem+json";

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Cadastra um funcionário")
    @ApiResponse(responseCode = "201", description = "Funcionário criado; o header Location aponta para ele")
    @ApiResponse(responseCode = "400", description = "Dados inválidos; o campo errors lista cada campo com problema",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    public ResponseEntity<FuncionarioResponse> criar(@Valid @RequestBody FuncionarioRequest request) {
        Funcionario criado = service.criar(request.nome(), request.designacao(), request.salario(),
                request.telefone(), request.endereco());

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.getId())
                .toUri();

        return ResponseEntity.created(location).body(FuncionarioResponse.de(criado));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um funcionário pelo ID")
    @ApiResponse(responseCode = "200", description = "Funcionário encontrado")
    @ApiResponse(responseCode = "400", description = "ID não numérico",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    public FuncionarioResponse buscarPorId(@PathVariable Long id) {
        return FuncionarioResponse.de(service.buscarPorId(id));
    }

    @GetMapping
    @Operation(summary = "Lista todos os funcionários")
    @ApiResponse(responseCode = "200", description = "Lista, que pode estar vazia")
    public List<FuncionarioResponse> listar() {
        return service.listar().stream()
                .map(FuncionarioResponse::de)
                .toList();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Substitui todos os dados de um funcionário")
    @ApiResponse(responseCode = "200", description = "Funcionário atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos ou ID não numérico",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    public FuncionarioResponse atualizar(@PathVariable Long id, @Valid @RequestBody FuncionarioRequest request) {
        return FuncionarioResponse.de(service.atualizar(id, request.nome(), request.designacao(),
                request.salario(), request.telefone(), request.endereco()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um funcionário")
    @ApiResponse(responseCode = "204", description = "Funcionário excluído")
    @ApiResponse(responseCode = "400", description = "ID não numérico",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado",
            content = @Content(mediaType = PROBLEMA, schema = @Schema(implementation = ProblemDetail.class)))
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
