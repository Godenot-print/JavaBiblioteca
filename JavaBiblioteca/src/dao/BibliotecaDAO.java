package dao;

import model.Livro;
import util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaDAO {

    // 1. ATUALIZAR (CREATE)
    public void atualizar(Livro livro) {
        Connection conn = null;
        PreparedStatement stmt = null;

        // Tabela alterada para 'livro'
        String sql = "INSERT INTO livro (titulo, autor, genero, idioma, quantidade, preco) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            conn = Conexao.getConexao(); 
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getGenero());
            stmt.setString(4, livro.getIdioma());
            stmt.setInt(5, livro.getQuantidade());
            stmt.setString(6, livro.getPreco());

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar no banco: " + e.getMessage());
        } finally {
            fecharConexoes(conn, stmt, null);
        }
    }

    // 3. LISTAR (READ ALL)
    public List<Livro> inserir() {
        List<Livro> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        String sql = "SELECT * FROM livro ORDER BY id DESC";

        try {
            conn = Conexao.getConexao();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Livro a = new Livro();
                a.setId(rs.getInt("id"));
                a.setTitulo(rs.getString("titulo"));
                a.setAutor(rs.getString("autor"));
                a.setGenero(rs.getString("genero"));
                a.setIdioma(rs.getString("idioma"));
                a.setQuantidade(rs.getInt("quantidade"));
                a.setPreco(rs.getString("preco"));
                lista.add(a);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao inserir alunos: " + e.getMessage());
        } finally {
            fecharConexoes(conn, stmt, rs);
        }
        return lista;
    }

    // 4. EXCLUIR (DELETE)
    public void excluir(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        String sql = "DELETE FROM aluno WHERE id = ?"; 
        try {
            conn = Conexao.getConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir no banco: " + e.getMessage());
        } finally {
            fecharConexoes(conn, stmt, null);
        }
    }

    // 5. BUSCAR POR ID (Para preencher o formulário)
    public Livro buscarPorId(int id) {
        String sql = "SELECT * FROM aluno WHERE id = ?";
        Livro a = new Livro();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.getConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                a.setId(rs.getInt("id"));
                a.setTitulo(rs.getString("titulo"));
                a.setAutor(rs.getString("autor"));
                a.setGenero(rs.getString("rg"));
                a.setIdioma(rs.getString("idioma"));
                a.setQuantidade(rs.getInt("quantidade"));
                a.setPreco(rs.getString("preco"));
        
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            fecharConexoes(conn, stmt, rs);
        }
        return a;
    }

    private void fecharConexoes(Connection conn, PreparedStatement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}