package com.ruanmattos.esiggrouprecrutamento.model;


import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "pessoa_salario_consolidado")
public class PessoaSalarioConsolidado implements Serializable {

    private static final long serialVersionUID = 1L;

    //@GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Id
    private Integer id;

    private Integer pessoa_id;
    private String nome_pessoa;
    private String nome_cargo;
    private Integer salario;

    public PessoaSalarioConsolidado() {
    }

    public PessoaSalarioConsolidado(Integer id, Integer pessoa_id, String nome_pessoa, String nome_cargo, Integer salario) {
        this.id = id;
        this.pessoa_id = pessoa_id;
        this.nome_pessoa = nome_pessoa;
        this.nome_cargo = nome_cargo;
        this.salario = salario;
    }

    public PessoaSalarioConsolidado(Integer pessoa_id, String nome_pessoa, String nome_cargo, Integer salario) {
        this.pessoa_id = pessoa_id;
        this.nome_pessoa = nome_pessoa;
        this.nome_cargo = nome_cargo;
        this.salario = salario;
    }

    public Integer getId() {
        return id;
    }

    public Integer getPessoa_id() {
        return pessoa_id;
    }

    public void setPessoa_id(Integer pessoa_id) {
        this.pessoa_id = pessoa_id;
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
}
