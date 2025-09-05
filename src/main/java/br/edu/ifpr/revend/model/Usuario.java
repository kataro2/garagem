
package br.edu.ifpr.revend.model;

/**
 *
 * @author Lenovo
 */
public class Usuario {
    private int idUsuarrio;
    private String nome;
    private String email;
    private String senha;

    public Usuario() {
    }

    public Usuario(int idUsuarrio, String nome, String email, String senha) {
        this.idUsuarrio = idUsuarrio;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public int getId() {
        return idUsuarrio;
    }

    public void setId(int id) {
        this.idUsuarrio = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getIdUsuarrio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
