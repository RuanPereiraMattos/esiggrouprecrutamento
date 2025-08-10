package com.ruanmattos.esiggrouprecrutamento.model;

public class CalcularPessoaSalarioConsolidado {

    private final Integer pessoa_id;
    private String nome_pessoa;
    private String nome_cargo;
    private Integer salario;
    private VencimentoType tipo;

    public CalcularPessoaSalarioConsolidado(Integer pessoa_id, String nome_pessoa, String nome_cargo, Integer salario, VencimentoType tipo) {
        this.pessoa_id = pessoa_id;
        this.nome_pessoa = nome_pessoa;
        this.nome_cargo = nome_cargo;
        this.salario = salario;
        this.tipo = tipo;
    }

    public Integer getPessoa_id() {
        return pessoa_id;
    }

    public String getNome_pessoa() {
        return nome_pessoa;
    }

    public void setNome_pessoa(String nome_pessoa) {
        this.nome_pessoa = nome_pessoa;
    }

    public String getNome_cargo() {
        return nome_cargo;
    }

    public void setNome_cargo(String nome_cargo) {
        this.nome_cargo = nome_cargo;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public VencimentoType getTipo() {
        return tipo;
    }

    public void setTipo(VencimentoType tipo) {
        this.tipo = tipo;
    }

}