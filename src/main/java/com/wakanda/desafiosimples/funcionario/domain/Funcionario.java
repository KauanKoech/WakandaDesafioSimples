package com.wakanda.desafiosimples.funcionario.domain;

import java.math.BigDecimal;
import java.util.Objects;

public final class Funcionario {

    private final Long id;
    private final String nome;
    private final String designacao;
    private final BigDecimal salario;
    private final String telefone;
    private final String endereco;

    public Funcionario(Long id, String nome, String designacao, BigDecimal salario, String telefone, String endereco) {
        this.id = id;

        this.nome = Objects.requireNonNull(nome, "Nome não pode ser nulo").trim();
        if(this.nome.isBlank()) throw new IllegalArgumentException("Nome não pode ser vazio ou conter apenas espaços em branco");

        this.designacao = Objects.requireNonNull(designacao, "Designação não pode ser nulo").trim();
        if(this.designacao.isBlank()) throw new IllegalArgumentException("Designação não pode ser vazio ou conter apenas espaços em branco");

        this.salario = Objects.requireNonNull(salario, "Salário não pode ser nulo");
        if(this.salario.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Salário deve ser maior que zero");

        this.telefone = Objects.requireNonNull(telefone, "Telefone não pode ser nulo").trim();
        if(this.telefone.isBlank()) throw new IllegalArgumentException("Telefone não pode ser vazio ou conter apenas espaços em branco");

        this.endereco = Objects.requireNonNull(endereco, "Endereço não pode ser nulo").trim();
        if(this.endereco.isBlank()) throw new IllegalArgumentException("Endereço não pode ser vazio ou conter apenas espaços em branco");
    }

    public Funcionario withId(Long novoId) {
        if(this.id != null) throw new IllegalArgumentException("id já atribuido");
        if (novoId == null) throw new NullPointerException("novoId não pode ser nulo");
        return new Funcionario(novoId, nome, designacao, salario, telefone, endereco);
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDesignacao() {
        return designacao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }
}
