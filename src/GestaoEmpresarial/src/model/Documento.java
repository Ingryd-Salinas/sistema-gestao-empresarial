package model;

/**
 * Classe modelo para gerar um objeto do tipo Documento
 * @author Ingryd Salinas
 * @since 21/05/2026 - 10:04:35
 * 
 */
public class Documento {
    private int id;
    private String tipo;
    private String numero;
    
    public Documento() {} //Dois constructors para a mesma classe
                          //Permite instanciar duas formas diferentes: sem nada ou inserindo tipo e numero
    
    public Documento(String tipo, String numero) {
        this.tipo = tipo;
        this.numero = numero;
    }

    public int getId() {  return id;  }
    public void setId(int id) {  this.id = id;  }

    public String getTipo() {  return tipo;  }
    public void setTipo(String tipo) {  this.tipo = tipo;  }

    public String getNumero() {  return numero;  }
    public void setNumero(String numero) {  this.numero = numero;  }
    
}
