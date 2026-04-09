package aplication;

import dao.DisciplinaDAO;
import dao.DisciplinaImp;
import db.DB;
import entities.Disciplina;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class App {

    public static void main(String[] args) throws SQLException, IOException {
        
        System.out.println("=== INICIANDO CONEXÃO COM O BANCO ===");
        Connection conn = DB.getConexao();
        
        DisciplinaDAO dao = new DisciplinaImp(conn);

        try {
            System.out.println("\n=== TESTE 1: INSERIR (Create) ===");
            Disciplina novaDisciplina = new Disciplina(0, "Desenvolvimento Web", 80);
            dao.insert(novaDisciplina);
            
            System.out.println("\n=== TESTE 2: BUSCAR POR ID (Read) ===");
            Disciplina disciplinaBuscada = dao.findById(novaDisciplina.getIdDisciplina());
            if (disciplinaBuscada != null) {
                System.out.println("Encontrado no banco: " + disciplinaBuscada.getNomeDisciplina() + " | Carga: " + disciplinaBuscada.getCargaHoraria() + "h");
            }

            System.out.println("\n=== TESTE 3: ATUALIZAR (Update) ===");
            disciplinaBuscada.setCargaHoraria(120);
            disciplinaBuscada.setNomeDisciplina("Desenvolvimento Web Avançado");
            dao.update(disciplinaBuscada);

            System.out.println("\n=== TESTE 4: BUSCAR TODOS (Read All) ===");
            dao.insert(new Disciplina(0, "Engenharia de Software", 60));
            
            List<Disciplina> lista = dao.findAll();
            for (Disciplina d : lista) {
                System.out.println(" -> ID: " + d.getIdDisciplina() + " | Nome: " + d.getNomeDisciplina() + " (" + d.getCargaHoraria() + "h)");
            }

            System.out.println("\n=== TESTE 5: DELETAR (Delete) ===");
            System.out.println("Deletando o ID: " + novaDisciplina.getIdDisciplina());
            dao.deleteById(novaDisciplina.getIdDisciplina());
            
            System.out.println("Lista após deleção:");
            lista = dao.findAll();
            for (Disciplina d : lista) {
                System.out.println(" -> ID: " + d.getIdDisciplina() + " | Nome: " + d.getNomeDisciplina() + " (" + d.getCargaHoraria() + "h)");
            }

        } catch (Exception e) {
            System.out.println("Ocorreu um erro durante a execução: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DB.closeConnection();
            System.out.println("\n=== CONEXÃO FECHADA ===");
        }
    }
}