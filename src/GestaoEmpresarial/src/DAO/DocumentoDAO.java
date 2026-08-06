package DAO;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Documento;
import model.ModuloConexao;

/**
 * Camada de acesso a dados para a entidade Documento.
 * Controla os registros de identificação civil/profissional, mapeando chaves
 * estrangeiras e garantindo o isolamento das consultas vinculadas por funcionário.
 * @author Ingryd Salinas
 * @since 21/05/2026 - 10:15:14
 * 
 */
public class DocumentoDAO {
    public void cadastrarDocumento(Documento doc, int funcionarioId) {
        String sql = "INSERT INTO documento (tipo, numero, funcionario_id) VALUES (?,?,?)";
        
        try(Connection con = ModuloConexao.conectar();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, doc.getTipo());
            stmt.setString(2, doc.getNumero());
            stmt.setInt(3, funcionarioId); //Chave estrangeira
            
            stmt.execute();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar documento: " + e.getMessage());
        }
    }
    
    public List<Documento> listarPorFuncionario(int funcionarioId) {
        List<Documento> lista = new ArrayList<>();
        String sql = "SELECT * FROM documento WHERE funcionario_id = ?";
        
        try(Connection con = ModuloConexao.conectar();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setInt(1, funcionarioId);
            try(ResultSet rs = stmt.executeQuery()) {
                while(rs.next()) {
                    Documento doc = new Documento (
                        rs.getString("tipo"),
                        rs.getString("numero")
                    );
                    doc.setId(rs.getInt("id"));
                    lista.add(doc);
                }
            }
            
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar documento" + e.getMessage());
        }
        return lista;
    }
    
    public void alterarDocumento(Documento doc) {
        String sql = "UPDATE documento SET tipo = ?, numero = ? WHERE id = ?";
        
        try(Connection con = ModuloConexao.conectar();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, doc.getTipo());
            stmt.setString(2, doc.getNumero());
            stmt.setInt(3, doc.getId()); 
            
            stmt.execute();
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar documento: " + e.getMessage());
        }
    }
    
    public void excluirDocumento(Documento doc) {
        String sql = "DELETE FROM documento WHERE id = ?";
        
        try(Connection con = ModuloConexao.conectar();
                PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setInt(1, doc.getId()); 
            stmt.execute();
            
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir documento: " + e.getMessage());
        }
    }
}
