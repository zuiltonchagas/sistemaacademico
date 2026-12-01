package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public void adicionar(Aluno aluno) {
        String sql = "INSERT INTO alunos (nome, matricula, email, curso) VALUES (?, ?, ?, ?)";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getMatricula());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getCurso());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar aluno", e);
        }
    }

    public void atualizar(Aluno aluno) {
        String sql = "UPDATE alunos SET nome = ?, matricula = ?, email = ?, curso = ? WHERE id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getMatricula());
            stmt.setString(3, aluno.getEmail());
            stmt.setString(4, aluno.getCurso());
            stmt.setLong(5, aluno.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar aluno", e);
        }
    }

    public void remover(Long id) {
        String sql = "DELETE FROM alunos WHERE id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover aluno", e);
        }
    }

    public Aluno buscarPorId(Long id) {
        String sql = "SELECT id, nome, matricula, email, curso, criado_em FROM alunos WHERE id = ?";
        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar aluno", e);
        }
    }

    public List<Aluno> listar() {
        return listarPorNome(null);
    }

    public List<Aluno> listarPorNome(String filtro) {
        List<Aluno> alunos = new ArrayList<>();
        boolean temFiltro = filtro != null && !filtro.isBlank();
        String sql = "SELECT id, nome, matricula, email, curso, criado_em FROM alunos" +
                (temFiltro ? " WHERE LOWER(nome) LIKE LOWER(?)" : "") +
                " ORDER BY nome";

        try (Connection con = new ConnectionFactory().getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            if (temFiltro) {
                stmt.setString(1, "%" + filtro + "%");
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    alunos.add(mapear(rs));
                }
            }
            return alunos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar alunos", e);
        }
    }

    public long contar() {
        String sql = "SELECT COUNT(*) FROM alunos";
        try (Connection con = new ConnectionFactory().getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            rs.next();
            return rs.getLong(1);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao contar alunos", e);
        }
    }

    private Aluno mapear(ResultSet rs) throws SQLException {
        Aluno aluno = new Aluno();
        aluno.setId(rs.getLong("id"));
        aluno.setNome(rs.getString("nome"));
        aluno.setMatricula(rs.getString("matricula"));
        aluno.setEmail(rs.getString("email"));
        aluno.setCurso(rs.getString("curso"));
        Timestamp criado = rs.getTimestamp("criado_em");
        if (criado != null) {
            aluno.setCriadoEm(criado.toLocalDateTime());
        }
        return aluno;
    }
}
