/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

/**
 * Camada de acesso a dados para a entidade Cliente.
 * Realiza a manipulação direta da tabela de funcionários, incluindo rotinas
 * de amostragem de dados e vetores analíticos de médias e totais salariais.
 * 
 * @author Ingryd Salinas
 */

import java.sql.CallableStatement;
import model.Funcionario;
import model.ModuloConexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;

public class FuncionarioDAO {
    
    public ArrayList<Funcionario> listarBusca(String busca){
        
        ArrayList<Funcionario> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM funcionario "
                      + "WHERE nome LIKE ? "
                      + "OR cargo LIKE ?";
        
        try (Connection con = ModuloConexao.conectar();
             CallableStatement stmt = con.prepareCall(sql);){
            
            String filtro = "%" + busca + "%";

            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                
                Funcionario f = new Funcionario();

                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                
                lista.add(f);
            }//fim while
        } catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Erro ao listar eventos: " + ex.getMessage());
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Erro inesperado: " + e.getMessage());
            return null;
        }//fim catch
        
        return lista;
        
    }//fim listar
    
    public int cadastrarFuncionario(Funcionario obj) {
        
        String sql = "INSERT INTO funcionario (nome, cargo, salario_base) VALUES (?, ?, ?)";
        int idGerado = 0;
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, obj.getNome());
            stmt.setString(2, obj.getCargo());
            stmt.setDouble(3, obj.getSalarioBase());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Funcionário cadastrado com sucesso na base de dados!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao tentar cadastrar: " + e.getMessage());
        }
        
        return idGerado;
    }
    
    public void alterarFuncionario(Funcionario obj) {

        String sql = "UPDATE funcionario SET nome = ?, cargo = ?, salario_base = ? WHERE id = ?";
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            
            stmt.setString(1, obj.getNome());
            stmt.setString(2, obj.getCargo());
            stmt.setDouble(3, obj.getSalarioBase());
            stmt.setInt(4, obj.getId()); // O ID garante que só este funcionário será alterado
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Funcionário alterado com sucesso!");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao alterar: " + e.getMessage());
        }
    }

    public ArrayList<Funcionario> listarTodos() {
        ArrayList<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";
        
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            // O ResultSet funciona como um cursor que lê linha a linha do banco
            while (rs.next()) {
                // construtor que pede nome e salário base foi usado
                Funcionario f = new Funcionario(
                    rs.getString("nome"),  
                    rs.getDouble("salario_base"),
                    rs.getString("cargo")
                );
                
                // Dados restantes foram preenchidos
                f.setId(rs.getInt("id"));
                f.setCargo(rs.getString("cargo"));
                
                // o funcionário montado foi adicionado à lista
                lista.add(f);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar funcionários no banco: " + e.getMessage());
        }
        
        return lista;
    }
    
    public void excluirFuncionario(Funcionario obj){
        String sql = "DELETE FROM funcionario WHERE id = ?";
        try (Connection con = ModuloConexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)){
            
            stmt.setInt(1, obj.getId());
            stmt.execute();
        
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao tentar excluir: " + e.getMessage());
        }
    }
    
    public void popularBancoComDadosFicticios(){
        String[] nomes = {"Draculaura", "Cleo", "Ghoulia", "Abbey", "Deuce", "Roronoa", "Diva", "Venus", "Clawdeen", "Lagoona"};
        String[] sobrenomes = {"Fang", "De Nile", "Yelps", "Bominable", "Gorgon", "Zorro", "Fogo", "McflyTrap", "Wolf", "Blue"};
        String[] cargos = {"Funcionário comum", "Gerente", "Horista"};
       
        java.util.Random rand = new java.util.Random();
        
        for(int i 
                = 0; i < 100; i++){
            
            String nomeCompleto = nomes[rand.nextInt(10)] + " " +
                                  nomes[rand.nextInt(10)] + " de " +
                                  sobrenomes[rand.nextInt(10)] + " " +
                                  sobrenomes[rand.nextInt(10)];
            
            if(!this.existeFuncionarioPorNome(nomeCompleto)) {
                
                String cargo = cargos[rand.nextInt(3)];
                double salario = 1400 + (rand.nextDouble() * 10600);
                
                model.Funcionario f = new model.Funcionario(nomeCompleto, salario, cargo);
                f.setCargo(cargo);
                
                this.cadastrarFuncionario(f);
            }
    
        }
    }

    public boolean existeFuncionarioPorNome(String nomeCompleto) {
        String sql = "SELECT COUNT(*) FROM funcionario WHERE nome = ?";
        
        try(java.sql.Connection con = model.ModuloConexao.conectar();
            java.sql.PreparedStatement stmt = con.prepareStatement(sql)){
            
            stmt.setString(1, nomeCompleto);
            
            try(java.sql.ResultSet rs = stmt.executeQuery()){
                if(rs.next())
                    return rs.getInt(1) > 0; //Se a contagem for maior que 0, o nome já existe
            }
        } catch (java.sql.SQLException e){
            javax.swing.JOptionPane.showMessageDialog(null, "Erro ao verificar duplicidade: " + e.getMessage());
        }
        
        return false;
    }
    
    public double[] obterEstatísticasEmVetor() {
        double[] valores_estatisticas;
        valores_estatisticas = new double[16];
        
        String sql = "SELECT " +
                     //Quantidades
                     "COUNT(*) as total, " +
                     "SUM(CASE WHEN cargo = 'Funcionario comum' THEN 1 ELSE 0 END) as qtd_comum, " +
                     "SUM(CASE WHEN cargo = 'Gerente' THEN 1 ELSE 0 END) as qtd_gerente, " +
                     "SUM(CASE WHEN cargo = 'Horista' THEN 1 ELSE 0 END) as qtd_horista, " +
                     //Médias
                     "AVG(salario_base) as media_geral, " +
                     "AVG(CASE WHEN cargo = 'Funcionario comum' THEN salario_base END) as media_comum, " +
                     "AVG(CASE WHEN cargo = 'Gerente' THEN salario_base END) as media_gerente, " +
                     "AVG(CASE WHEN cargo = 'Horista' THEN salario_base END) as media_horista, " +
                     //Máximos
                     "MAX(salario_base) as max_geral, " +
                     "MAX(CASE WHEN cargo = 'Funcionario comum' THEN salario_base END) as max_comum, " +
                     "MAX(CASE WHEN cargo = 'Gerente' THEN salario_base END) as max_gerente, " +
                     "MAX(CASE WHEN cargo = 'Horista' THEN salario_base END) as max_horista, " +
                     //Máximos
                     "MIN(salario_base) as min_geral, " +
                     "MIN(CASE WHEN cargo = 'Funcionario comum' THEN salario_base END) as min_comum, " +
                     "MIN(CASE WHEN cargo = 'Gerente' THEN salario_base END) as min_gerente, " +
                     "MIN(CASE WHEN cargo = 'Horista' THEN salario_base END) as min_horista " + 
                     " FROM funcionario";
        
        try(java.sql.Connection con = model.ModuloConexao.conectar();
            java.sql.PreparedStatement stmt = con.prepareStatement(sql);
            java.sql.ResultSet rs = stmt.executeQuery()) {
                
                if(rs.next()) {
                    //1. Quantidades
                    valores_estatisticas[0] = rs.getDouble("total");
                    valores_estatisticas[1] = rs.getDouble("qtd_comum");
                    valores_estatisticas[2] = rs.getDouble("qtd_gerente");
                    valores_estatisticas[3] = rs.getDouble("qtd_horista");
                    
                    //2. Médias
                    valores_estatisticas[4] = rs.getDouble("media_geral");
                    valores_estatisticas[5] = rs.getDouble("media_comum");
                    valores_estatisticas[6] = rs.getDouble("media_gerente");
                    valores_estatisticas[7] = rs.getDouble("media_horista");
                    
                    //3. Máximos
                    valores_estatisticas[8] = rs.getDouble("max_geral");
                    valores_estatisticas[9] = rs.getDouble("max_comum");
                    valores_estatisticas[10] = rs.getDouble("max_gerente");
                    valores_estatisticas[11] = rs.getDouble("max_horista");
                    
                    //4. Mínimos
                    valores_estatisticas[12] = rs.getDouble("min_geral");
                    valores_estatisticas[13] = rs.getDouble("min_comum");
                    valores_estatisticas[14] = rs.getDouble("min_gerente");
                    valores_estatisticas[15] = rs.getDouble("min_horista");
                }
            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(null, "Erro ao processar estatísticas completas: " + e.getMessage());
                    
              }
        
        return valores_estatisticas;
                     
    }
    
}
