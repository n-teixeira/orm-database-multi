package com.condominio.orm.mybatis.mapper;

import com.condominio.core.entity.Morador;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface MoradorMapperMyBatis {
    
    @Insert("INSERT INTO morador (nome, cpf, telefone, apartamento_id) " +
            "VALUES (#{nome}, #{cpf}, #{telefone}, #{apartamentoId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Morador morador);
    
    @Select("SELECT id, nome, cpf, telefone, apartamento_id as apartamentoId " +
            "FROM morador WHERE id = #{id}")
    Morador findById(Long id);
    
    @Select("SELECT id, nome, cpf, telefone, apartamento_id as apartamentoId " +
            "FROM morador")
    List<Morador> findAll();
    
    @Update("UPDATE morador SET nome = #{nome}, cpf = #{cpf}, " +
            "telefone = #{telefone}, apartamento_id = #{apartamentoId} WHERE id = #{id}")
    void update(Morador morador);
    
    @Delete("DELETE FROM morador WHERE id = #{id}")
    void delete(Long id);
    
    @Select("SELECT id, nome, cpf, telefone, apartamento_id as apartamentoId " +
            "FROM morador WHERE apartamento_id = #{apartamentoId}")
    List<Morador> findByApartamentoId(Long apartamentoId);
}

