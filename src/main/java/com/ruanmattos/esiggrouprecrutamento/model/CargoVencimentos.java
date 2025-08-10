package com.ruanmattos.esiggrouprecrutamento.model;


import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "cargo_vencimentos")
public class CargoVencimentos implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    //@GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    // @ManyToOne
    // @JoinColumn(name = "id")
    private Integer cargo_id;

    // @ManyToOne
    // @JoinColumn(name = "id")
    private Integer vencimento_id;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCargo_id() {
        return cargo_id;
    }

    public void setCargo_id(Integer cargo_id) {
        this.cargo_id = cargo_id;
    }

    public Integer getVencimento_id() {
        return vencimento_id;
    }

    public void setVencimento_id(Integer vencimento_id) {
        this.vencimento_id = vencimento_id;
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
        CargoVencimentos other = (CargoVencimentos) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public String toString() {
        return "CargoVencimentos [id=" + id + "]";
    }

}
