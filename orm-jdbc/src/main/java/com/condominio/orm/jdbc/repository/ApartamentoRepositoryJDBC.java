package com.condominio.orm.jdbc.repository;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.ApartamentoRepository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ApartamentoRepositoryJDBC implements ApartamentoRepository {
    
    private DataSource dataSource;

    public ApartamentoRepositoryJDBC(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Apartamento save(Apartamento apartamento) {
        String sql = "INSERT INTO apartamento (numero, bloco, andar, metragem) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, apartamento.getNumero());
            stmt.setString(2, apartamento.getBloco());
            stmt.setInt(3, apartamento.getAndar());
            stmt.setDouble(4, apartamento.getMetragem());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    apartamento.setId(rs.getLong(1));
                }
            }
            
            return apartamento;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar apartamento", e);
        }
    }

    @Override
    public Optional<Apartamento> findById(Long id) {
        String sql = "SELECT * FROM apartamento WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
            }
            
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar apartamento por ID", e);
        }
    }

    @Override
    public List<Apartamento> findAll() {
        String sql = "SELECT * FROM apartamento";
        List<Apartamento> apartamentos = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                apartamentos.add(mapResultSet(rs));
            }
            
            return apartamentos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar todos os apartamentos", e);
        }
    }

    @Override
    public Apartamento update(Apartamento apartamento) {
        String sql = "UPDATE apartamento SET numero = ?, bloco = ?, andar = ?, metragem = ? WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, apartamento.getNumero());
            stmt.setString(2, apartamento.getBloco());
            stmt.setInt(3, apartamento.getAndar());
            stmt.setDouble(4, apartamento.getMetragem());
            stmt.setLong(5, apartamento.getId());
            
            stmt.executeUpdate();
            
            return apartamento;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar apartamento", e);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM apartamento WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar apartamento", e);
        }
    }

    @Override
    public List<Apartamento> findByBloco(String bloco) {
        String sql = "SELECT * FROM apartamento WHERE bloco = ?";
        List<Apartamento> apartamentos = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, bloco);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    apartamentos.add(mapResultSet(rs));
                }
            }
            
            return apartamentos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar apartamentos por bloco", e);
        }
    }

    private Apartamento mapResultSet(ResultSet rs) throws SQLException {
        return new Apartamento(
            rs.getLong("id"),
            rs.getString("numero"),
            rs.getString("bloco"),
            rs.getInt("andar"),
            rs.getDouble("metragem")
        );
    }
}

