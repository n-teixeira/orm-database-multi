package com.condominio.orm.jpa.mapper;

import com.condominio.core.entity.Morador;
import com.condominio.orm.jpa.entity.MoradorJPA;

public class MoradorMapper {
    
    public static Morador toDomain(MoradorJPA jpa) {
        if (jpa == null) return null;
        return new Morador(
            jpa.getId(),
            jpa.getNome(),
            jpa.getCpf(),
            jpa.getTelefone(),
            jpa.getApartamentoId()
        );
    }
    
    public static MoradorJPA toJPA(Morador domain) {
        if (domain == null) return null;
        MoradorJPA jpa = new MoradorJPA();
        jpa.setId(domain.getId());
        jpa.setNome(domain.getNome());
        jpa.setCpf(domain.getCpf());
        jpa.setTelefone(domain.getTelefone());
        jpa.setApartamentoId(domain.getApartamentoId());
        return jpa;
    }
}

