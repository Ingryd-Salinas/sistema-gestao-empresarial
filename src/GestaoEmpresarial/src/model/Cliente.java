/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe modelo para gerar um objeto do tipo Cliente
 * @author Ingryd Salinas
 * @since Classe criada em 28 de mai. de 2026 - 17:56:38
 */
public class Cliente {
    
    private int id;
    protected String nome;
    protected String cnpj;
    protected String endereco;
    protected double volume;
    protected String ramo;
    
    private List<Documento> documentos = new ArrayList<>();

    public Cliente(String nome, String cnpj, String endereco, double volume, String ramo) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.volume = volume;
        this.ramo = ramo;
    }

    public Cliente() {
       
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public String getRamo() {
        return ramo;
    }

    public void setRamo(String ramo) {
        this.ramo = ramo;
    }

    public List<Documento> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<Documento> documentos) {
        this.documentos = documentos;
    }
    
    public void adicionarDocumento(Documento doc){
        this.documentos.add(doc); //add é método padrão de java.util.list para inserir elementos no array
    }

}
