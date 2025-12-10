package com.condominio.orm.jdbc.repository;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.MoradorRepository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MoradorRepositoryJDBC implements MoradorRepository {
    
    private DataSource dataSource;

    public MoradorRepositoryJDBC(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setDataSource(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Morador save(Morador morador) {
        String sql = "INSERT INTO morador (nome, cpf, telefone, apartamento_id) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, morador.getNome());
            stmt.setString(2, morador.getCpf());
            stmt.setString(3, morador.getTelefone());
            stmt.setLong(4, morador.getApartamentoId());
            
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    morador.setId(rs.getLong(1));
                }
            }
            
            return morador;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar morador", e);
        }
    }

    @Override
    public Optional<Morador> findById(Long id) {
        String sql = "SELECT * FROM morador WHERE id = ?";
        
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
            throw new RuntimeException("Erro ao buscar morador por ID", e);
        }
    }

    @Override
    public List<Morador> findAll() {
        String sql = "SELECT * FROM morador";
        List<Morador> moradores = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                moradores.add(mapResultSet(rs));
            }
            
            return moradores;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar todos os moradores", e);
        }
    }

    @Override
    public Morador update(Morador morador) {
        String sql = "UPDATE morador SET nome = ?, cpf = ?, telefone = ?, apartamento_id = ? WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, morador.getNome());
            stmt.setString(2, morador.getCpf());
            stmt.setString(3, morador.getTelefone());
            stmt.setLong(4, morador.getApartamentoId());
            stmt.setLong(5, morador.getId());
            
            stmt.executeUpdate();
            
            return morador;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar morador", e);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM morador WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar morador", e);
        }
    }

    @Override
    public List<Morador> findByApartamentoId(Long apartamentoId) {
        String sql = "SELECT * FROM morador WHERE apartamento_id = ?";
        List<Morador> moradores = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, apartamentoId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    moradores.add(mapResultSet(rs));
                }
            }
            
            return moradores;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar moradores por apartamento", e);
        }
    }

    private Morador mapResultSet(ResultSet rs) throws SQLException {
        return new Morador(
            rs.getLong("id"),
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("telefone"),
            rs.getLong("apartamento_id")
        );
    }
}

