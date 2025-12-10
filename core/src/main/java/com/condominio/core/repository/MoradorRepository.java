package com.condominio.core.repository;

import com.condominio.core.entity.Morador;
import java.util.List;
import java.util.Optional;

public interface MoradorRepository {
    
    Morador save(Morador morador);
    
    Optional<Morador> findById(Long id);
    
    List<Morador> findAll();
    
    Morador update(Morador morador);
    
    void delete(Long id);
    
    List<Morador> findByApartamentoId(Long apartamentoId);
}

