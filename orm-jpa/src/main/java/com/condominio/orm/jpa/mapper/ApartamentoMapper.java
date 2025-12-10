package com.condominio.orm.jpa.mapper;

import com.condominio.core.entity.Apartamento;
import com.condominio.orm.jpa.entity.ApartamentoJPA;

public class ApartamentoMapper {
    
    public static Apartamento toDomain(ApartamentoJPA jpa) {
        if (jpa == null) return null;
        return new Apartamento(
            jpa.getId(),
            jpa.getNumero(),
            jpa.getBloco(),
            jpa.getAndar(),
            jpa.getMetragem()
        );
    }
    
    public static ApartamentoJPA toJPA(Apartamento domain) {
        if (domain == null) return null;
        ApartamentoJPA jpa = new ApartamentoJPA();
        jpa.setId(domain.getId());
        jpa.setNumero(domain.getNumero());
        jpa.setBloco(domain.getBloco());
        jpa.setAndar(domain.getAndar());
        jpa.setMetragem(domain.getMetragem());
        return jpa;
    }
}

