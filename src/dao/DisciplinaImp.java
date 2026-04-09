package dao;

import entities.Disciplina;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaImp implements DisciplinaDAO {

    private final Connection conexao;

    public DisciplinaImp(Connection conexao) {
        this.conexao = conexao;
    }

    @Override
    public void insert(Disciplina obj) {
        if (obj == null) 
            throw new IllegalArgumentException("Disciplina não pode ser nula");

        if (obj.getNomeDisciplina() == null || obj.getNomeDisciplina().trim().isEmpty())
            throw new IllegalArgumentException("Nome da disciplina não pode ser vazio");
            
        if (obj.getCargaHoraria() <= 0)
            throw new IllegalArgumentException("Carga horária deve ser maior que zero");

        String sql = "INSERT INTO disciplina (nomedisciplina, cargahoraria) VALUES (?, ?)";
        
        try (PreparedStatement pst = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pst.setLong(1, obj.getIdDisciplina());
            pst.setInt(2, obj.getCargaHoraria());
            
            int linhas = pst.executeUpdate();

            if (linhas > 0) {
                try (ResultSet rs = pst.getGeneratedKeys()) {
                    if (rs.next()) {
                        obj.setIdDisciplina(rs.getInt(1));
                    }
                }
                System.out.println("Disciplina inserida: ID " + obj.getIdDisciplina() + " | " + obj.getIdDisciplina());
            } else {
                throw new RuntimeException("Nenhuma linha inserida para a disciplina: " + obj.getIdDisciplina());
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir disciplina", e);
        }
    }

    @Override
    public void update(Disciplina obj) {
        
        if (obj == null || obj.getIdDisciplina() <= 0)
            throw new IllegalArgumentException("Disciplina e ID válidos são obrigatórios para atualizar");

        String sql = "UPDATE disciplina SET nomedisciplina = ?, cargahoraria = ? WHERE iddisciplina = ?";
        
        try (PreparedStatement pst = conexao.prepareStatement(sql)) {
           
            pst.setLong(1, obj.getIdDisciplina());
            pst.setInt(2, obj.getCargaHoraria());
            pst.setLong(3, obj.getIdDisciplina());
            
            int linhas = pst.executeUpdate();

            if (linhas == 0) {
                throw new RuntimeException("Disciplina com ID " + obj.getIdDisciplina() + " não encontrada para atualização");
            }
            
            System.out.println("Disciplina atualizada: ID " + obj.getIdDisciplina() + " | " + obj.getIdDisciplina());
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar disciplina", e);
        }
    }

    @Override
    public void deleteById(Integer id) {
        
        if (id == null || id <= 0) throw new IllegalArgumentException("ID inválido para exclusão");

        String sql = "DELETE FROM disciplina WHERE iddisciplina = ?";
        
        try (PreparedStatement pst = conexao.prepareStatement(sql)) {
        
            pst.setLong(1, id);
            int linhas = pst.executeUpdate();
        
            if (linhas == 0) {
                throw new RuntimeException("Disciplina com ID " + id + " não existe");
            }
            
            System.out.println("Disciplina removida: ID " + id);
        
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar disciplina", e);
        }
    }

    @Override
    public Disciplina findById(Integer id) {
        
        if (id == null || id <= 0) return null;

        String sql = "SELECT iddisciplina, nomedisciplina, cargahoraria FROM disciplina WHERE iddisciplina = ?";
        
        try (PreparedStatement pst = conexao.prepareStatement(sql)) {
            
            pst.setLong(1, id);
        
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Disciplina(
                        rs.getInt("iddisciplina"), 
                        rs.getString("nomedisciplina"),
                        rs.getInt("cargahoraria")
                    );
                }
                return null;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar disciplina por ID", e);
        }
    }

    @Override
    public List<Disciplina> findAll() {
        
        List<Disciplina> disciplinas = new ArrayList<>();
        String sql = "SELECT iddisciplina, nomedisciplina, cargahoraria FROM disciplina";
        
        try (PreparedStatement pst = conexao.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                disciplinas.add(new Disciplina(
                    rs.getInt("iddisciplina"), 
                    rs.getString("nomedisciplina"),
                    rs.getInt("cargahoraria")
                ));
            }
            
            return disciplinas;
        
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar todas as disciplinas", e);
        }
    }
}