package com.condominio.orm.jpa.entity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "apartamento")
public class ApartamentoJPA implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero", nullable = false)
    private String numero;
    
    @Column(name = "bloco", nullable = false)
    private String bloco;
    
    @Column(name = "andar")
    private Integer andar;
    
    @Column(name = "metragem")
    private Double metragem;

    public ApartamentoJPA() {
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
}

