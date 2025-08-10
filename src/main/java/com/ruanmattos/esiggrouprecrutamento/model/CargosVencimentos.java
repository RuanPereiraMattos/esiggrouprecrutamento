package com.ruanmattos.esiggrouprecrutamento.model;

public class CargosVencimentos {

    private Integer id;
    private Integer id_cargo;
    private String nome_cargo;
    private Integer id_vencimento;
    private String descricao_vencimento;
    private Integer valor_vencimento;
    private VencimentoType tipo_vencimento;

    public CargosVencimentos(Integer id, Integer id_cargo, String nome_cargo, Integer id_vencimento, String descricao_vencimento, Integer valor_vencimento, VencimentoType tipo_vencimento) {
        this.id = id;
        this.id_cargo = id_cargo;
        this.nome_cargo = nome_cargo;
        this.id_vencimento = id_vencimento;
        this.descricao_vencimento = descricao_vencimento;
        this.valor_vencimento = valor_vencimento;
        this.tipo_vencimento = tipo_vencimento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId_cargo() {
        return id_cargo;
    }

    public void setId_cargo(Integer id_cargo) {
        this.id_cargo = id_cargo;
    }

    public String getNome_cargo() {
        return nome_cargo;
    }

    public void setNome_cargo(String nome_cargo) {
        this.nome_cargo = nome_cargo;
    }

    public Integer getId_vencimento() {
        return id_vencimento;
    }

    public void setId_vencimento(Integer id_vencimento) {
        this.id_vencimento = id_vencimento;
    }

    public String getDescricao_vencimento() {
        return descricao_vencimento;
    }

    public void setDescricao_vencimento(String descricao_vencimento) {
        this.descricao_vencimento = descricao_vencimento;
    }

    public Integer getValor_vencimento() {
        return valor_vencimento;
    }

    public void setValor_vencimento(Integer valor_vencimento) {
        this.valor_vencimento = valor_vencimento;
    }

    public VencimentoType getTipo_vencimento() {
        return tipo_vencimento;
    }

    public void setTipo_vencimento(VencimentoType tipo_vencimento) {
        this.tipo_vencimento = tipo_vencimento;
    }
}
