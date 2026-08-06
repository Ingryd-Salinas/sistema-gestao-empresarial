/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package DAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Cliente;
import model.ModuloConexao;

/**
 * Camada de acesso a dados para a entidade Cliente.
 * Realiza operações de inserção, atualização, remoção, listagem e cálculo
 * de métricas financeiras/segmentadas diretamente no banco de dados MySQL.
 * 
 * @author Ingryd Salinas
 * @since Classe criada em 28 de mai. de 2026 - 17:24:26
 */
public class ClienteDAO {
    
    public ArrayList<Cliente> listarBusca(String busca){
        
    ArrayList<Cliente> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM cliente "
                      + "WHERE nome LIKE ? "
                      + "OR ramo LIKE ?";
        
        try (Connection con = ModuloConexao.conectar();
             CallableStatement stmt = con.prepareCall(sql);){
            
            String filtro = "%" + busca + "%";

            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                
                Cliente c = new Cliente();

                c.setNome(rs.getString("nome"));
                c.setRamo(rs.getString("ramo"));
                
                lista.add(c);
            }//fim while
        } catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Erro ao listar eventos: " + ex.getMessage());
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Erro inesperado: " + e.getMessage());
            return null;
        }//fim catch
        
        return lista;
        
    }//fim listar

    public int cadastrarCliente(Cliente obj) {
        
        String sql = "INSERT INTO cliente (nome, cnpj, endereco, volume_vendas, ramo) VALUES (?, ?, ?, ?, ?)";
        int idGerado = 0;
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, obj.getNome());
            stmt.setString(2, obj.getCnpj());
            stmt.setString(3, obj.getEndereco());
            stmt.setDouble(4, obj.getVolume());
            stmt.setString(5, obj.getRamo());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso na base de dados!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao tentar cadastrar: " + e.getMessage());
        }
        
        return idGerado;
    }
    
    public void alterarCliente(Cliente obj) {

        String sql = "UPDATE cliente SET nome = ?, cnpj = ?, endereco = ?, volume_vendas = ?, ramo = ? WHERE id = ?";
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, obj.getNome());
            stmt.setString(2, obj.getCnpj());
            stmt.setString(3, obj.getEndereco());
            stmt.setDouble(4, obj.getVolume());
            stmt.setString(5, obj.getRamo());
            stmt.setInt(6, obj.getId()); // O ID garante que só este cliente será alterado
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Cliente alterado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar: " + e.getMessage());
        }
    }
    
    public ArrayList<Cliente> listarTodos() {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            // O ResultSet funciona como um cursor que lê linha a linha do banco
            while (rs.next()) {
                // Usa o construtor que pede nome, cnpj, endereco, volume e ramo
                Cliente c = new Cliente(
                    rs.getString("nome"),  
                    rs.getString("cnpj"),  
                    rs.getString("endereco"),  
                    rs.getDouble("volume_vendas"),
                    rs.getString("ramo")
                );
                
                // Preenche os dados restantes 
                c.setId(rs.getInt("id"));
                
                // Cliente montado é adicionado à lista
                lista.add(c);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar clientes no banco: " + e.getMessage());
        }
        
        return lista;
    }
    
    public void excluirCliente(Cliente obj){
        String sql = "DELETE FROM cliente WHERE id = ?";
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)){
            
            stmt.setInt(1, obj.getId());
            stmt.execute();
        
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao tentar excluir: " + e.getMessage());
        }
    }
    
    public double[] obterEstatísticasEmVetor() {
        double[] valores_estatisticas;
        valores_estatisticas = new double[16];
        
        String sql = "SELECT " +
                     //Quantidades
                     "COUNT(*) as total, " +
                     "SUM(CASE WHEN ramo = 'Entretenimento' THEN 1 ELSE 0 END) as qtd_entret, " +
                     "SUM(CASE WHEN ramo = 'Alimentício' THEN 1 ELSE 0 END) as qtd_alime, " +
                     "SUM(CASE WHEN ramo = 'Tecnologia' THEN 1 ELSE 0 END) as qtd_tecn, " +
                     //Médias
                     "AVG(volume_vendas) as media_geral, " +
                     "AVG(CASE WHEN ramo = 'Entretenimento' THEN volume_vendas END) as media_entret, " +
                     "AVG(CASE WHEN ramo = 'Alimentício' THEN volume_vendas END) as media_alime, " +
                     "AVG(CASE WHEN ramo = 'Tecnologia' THEN volume_vendas END) as media_tecn, " +
                     //Máximos
                     "MAX(volume_vendas) as max_geral, " +
                     "MAX(CASE WHEN ramo = 'Entretenimento' THEN volume_vendas END) as max_entret, " +
                     "MAX(CASE WHEN ramo = 'Alimentício' THEN volume_vendas END) as max_alime, " +
                     "MAX(CASE WHEN ramo = 'Tecnologia' THEN volume_vendas END) as max_tecn, " +
                     //Máximos
                     "MIN(volume_vendas) as min_geral, " +
                     "MIN(CASE WHEN ramo = 'Entretenimento' THEN volume_vendas END) as min_entret, " +
                     "MIN(CASE WHEN ramo = 'Alimentício' THEN volume_vendas END) as min_alime, " +
                     "MIN(CASE WHEN ramo = 'Tecnologia' THEN volume_vendas END) as min_tecn " + 
                     " FROM cliente";
        
        try(java.sql.Connection con = model.ModuloConexao.conectar();
            java.sql.PreparedStatement stmt = con.prepareStatement(sql);
            java.sql.ResultSet rs = stmt.executeQuery()) {
                
                if(rs.next()) {
                    //1. Quantidades
                    valores_estatisticas[0] = rs.getDouble("total");
                    valores_estatisticas[1] = rs.getDouble("qtd_entret");
                    valores_estatisticas[2] = rs.getDouble("qtd_alime");
                    valores_estatisticas[3] = rs.getDouble("qtd_tecn");
                    
                    //2. Médias
                    valores_estatisticas[4] = rs.getDouble("media_geral");
                    valores_estatisticas[5] = rs.getDouble("media_entret");
                    valores_estatisticas[6] = rs.getDouble("media_alime");
                    valores_estatisticas[7] = rs.getDouble("media_tecn");
                    
                    //3. Máximos
                    valores_estatisticas[8] = rs.getDouble("max_geral");
                    valores_estatisticas[9] = rs.getDouble("max_entret");
                    valores_estatisticas[10] = rs.getDouble("max_alime");
                    valores_estatisticas[11] = rs.getDouble("max_tecn");
                    
                    //4. Mínimos
                    valores_estatisticas[12] = rs.getDouble("min_geral");
                    valores_estatisticas[13] = rs.getDouble("min_entret");
                    valores_estatisticas[14] = rs.getDouble("min_alime");
                    valores_estatisticas[15] = rs.getDouble("min_tecn");
                }
            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(null, "Erro ao processar estatísticas completas: " + e.getMessage());
                    
              }
        
        return valores_estatisticas;
                     
    }
    
}
