package com.condominio.orm.mybatis.mapper;

import com.condominio.core.entity.Apartamento;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface ApartamentoMapperMyBatis {
    
    @Insert("INSERT INTO apartamento (numero, bloco, andar, metragem) " +
            "VALUES (#{numero}, #{bloco}, #{andar}, #{metragem})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Apartamento apartamento);
    
    @Select("SELECT * FROM apartamento WHERE id = #{id}")
    @Results(id = "apartamentoResult", value = {
        @Result(property = "id", column = "id"),
        @Result(property = "numero", column = "numero"),
        @Result(property = "bloco", column = "bloco"),
        @Result(property = "andar", column = "andar"),
        @Result(property = "metragem", column = "metragem")
    })
    Apartamento findById(Long id);
    
    @Select("SELECT * FROM apartamento")
    @ResultMap("apartamentoResult")
    List<Apartamento> findAll();
    
    @Update("UPDATE apartamento SET numero = #{numero}, bloco = #{bloco}, " +
            "andar = #{andar}, metragem = #{metragem} WHERE id = #{id}")
    void update(Apartamento apartamento);
    
    @Delete("DELETE FROM apartamento WHERE id = #{id}")
    void delete(Long id);
    
    @Select("SELECT * FROM apartamento WHERE bloco = #{bloco}")
    @ResultMap("apartamentoResult")
    List<Apartamento> findByBloco(String bloco);
}

