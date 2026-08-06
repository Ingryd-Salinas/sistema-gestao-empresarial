
package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe modelo para gerar um objeto do tipo Funcionário
 * @author Ingryd Salinas
 */

public class Funcionario {
    private int id;
    protected String nome;
    protected double salarioBase;
    protected String cargo;
    
    private List<Documento> documentos = new ArrayList<>();

    public Funcionario(String string, double d) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    public Funcionario() {
        
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public String getCargo() {
        return cargo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Funcionario(String nome, double salarioBase, String cargo) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.cargo = cargo;
    }

    public List<Documento> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<Documento> documentos) {
        this.documentos = documentos;
    }
    
    public void adicionarDocumento(Documento doc){
        this.documentos.add(doc);
    }
}
