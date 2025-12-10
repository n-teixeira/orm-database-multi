package com.condominio.core.entity;

import java.io.Serializable;
import java.util.Objects;

public class Apartamento implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String numero;
    private String bloco;
    private Integer andar;
    private Double metragem;

    public Apartamento() {
    }

    public Apartamento(Long id, String numero, String bloco, Integer andar, Double metragem) {
        this.id = id;
        this.numero = numero;
        this.bloco = bloco;
        this.andar = andar;
        this.metragem = metragem;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBloco() {
        return bloco;
    }

    public void setBloco(String bloco) {
        this.bloco = bloco;
    }

    public Integer getAndar() {
        return andar;
    }

    public void setAndar(Integer andar) {
        this.andar = andar;
    }

    public Double getMetragem() {
        return metragem;
    }

    public void setMetragem(Double metragem) {
        this.metragem = metragem;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Apartamento that = (Apartamento) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Apartamento{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", bloco='" + bloco + '\'' +
                ", andar=" + andar +
                ", metragem=" + metragem +
                '}';
    }
}

