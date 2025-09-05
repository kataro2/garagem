
package br.edu.ifpr.revend.dao;

import br.edu.ifpr.revend.database.Conect;
import br.edu.ifpr.revend.model.Garagem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Lenovo
 */
public class GaragemDAO {
    private Connection con;
    
    public ArrayList<Garagem> retornaListaDeGaragens(int idUsuario) throws SQLException{
        con = Conect.getConect();
        String sql = "SELECT * FROM tb_garagem WHERE usuario_id = ?";
        ArrayList<Garagem> listaDeGaragens = new ArrayList<>();
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                int idUsuarrio = 0;
                Garagem g = new Garagem(idUsuarrio);
                g.setId(rs.getInt("id"));
                g.setNome(rs.getString("nome"));
                g.setPais(rs.getString("pais"));
                g.setEstado(rs.getString("estado"));
                g.setCidade(rs.getString("cidade"));
                g.setBairro(rs.getString("bairro"));
                g.setRua(rs.getNString("rua"));
                g.setNumero(rs.getInt("numero"));
                g.setCep(rs.getInt("cep"));
                
                listaDeGaragens.add(g);
            }
        } catch (SQLException e) {
            System.out.println("ERRO, ao listar Garagens ->" + e);
        }finally{
            con.close();
            System.out.println("Conexão fechada. (Listar Garagens)");
        }
        return listaDeGaragens;
    }
}
