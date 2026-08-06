/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.ArrayList;

/**
 * Classe de repositório para gerenciar listas de dados na memória RAM.
 * @author Ingryd Salinas
 */
public class RepositorioDados {
    public static ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();
    public static ArrayList<Cliente> listaClientes = new ArrayList<>();
    
    private RepositorioDados(){
        
    }
}
