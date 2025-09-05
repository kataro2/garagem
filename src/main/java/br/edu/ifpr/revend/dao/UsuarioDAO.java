
package br.edu.ifpr.revend.dao;

import br.edu.ifpr.revend.database.Conect;
import br.edu.ifpr.revend.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Lenovo
 */
public class UsuarioDAO {
    private boolean usuarioLogado = false;
    private Connection con;
    private int id = 0;
    
    public boolean checarUsuario(String email, String senha) throws SQLException{
        con = Conect.getConect();
        
        String sql = "SELECT idUsuarrio, nome, email, senha"+"FROM tb_usuario WHERE email=? AND"+"senha=?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, senha);
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                usuarioLogado = true;
            }
        } catch (SQLException e) {
            System.out.println("ERRO,"+"não encontrei a tabela ->"+e);
        }finally{
            con.close();
            System.out.println("Conexão fechada");
        }
        
        return usuarioLogado;
    }
    
public int retornarId(String email, String senha) throws SQLException{
    con = Conect.getConect();
    String sql = "SELECT id FROM tb_usuario"+"WHERE email = ? AND senha= ?";
    try {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, senha);
        
        ResultSet rs = ps.executeQuery();
        while(rs.next()){
            id = rs.getInt("id");
        }
    } catch (SQLException e) {
        System.out.println("ERRO no id -> "+ e);
    }finally{
        con.close();
        System.out.println("Conexão fechada. (Buscar id)");
    }
    return id;
}
public void salvarUsuario(Usuario u) throws SQLException{
    con = Conect.getConect();
    
    String sql = "INSERT INTO tb_usuario(idUsuarrio, nome"
            +"email, senha)"
            +"VALUES(?, ?, ?, ?)";
    
    try {
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, u.getIdUsuarrio());
        ps.setString(2, u.getNome());
        ps.setString(3, u.getEmail());
        ps.setString(4, u.getSenha());
        
        ps.executeUpdate();
    } catch (SQLException e) {
        System.out.println("ERRO, não salvou no banco ->" + e);
    }finally{
        con.close();
        System.out.println("Conexão fechada(Cadastrar usuario)");
    }
}

}
