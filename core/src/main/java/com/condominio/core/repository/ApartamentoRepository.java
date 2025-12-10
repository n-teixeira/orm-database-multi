package com.condominio.core.repository;

import com.condominio.core.entity.Apartamento;
import java.util.List;
import java.util.Optional;

public interface ApartamentoRepository {
    
    Apartamento save(Apartamento apartamento);
    
    Optional<Apartamento> findById(Long id);
    
    List<Apartamento> findAll();
    
    Apartamento update(Apartamento apartamento);
    
    void delete(Long id);
    
    List<Apartamento> findByBloco(String bloco);
}

