package com.ruanmattos.esiggrouprecrutamento.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "vencimentos")
public class Vencimento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;
    private String descricao;
    private Integer valor;

    @Enumerated(EnumType.STRING)
    private VencimentoType tipo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getValor() {
        return valor;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }

    public VencimentoType getTipo() {
        return tipo;
    }

    public void setTipo(VencimentoType tipo) {
        this.tipo = tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Vencimento other = (Vencimento) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public String toString() {
        return "Vencimentos [id=" + id + "]";
    }

}
