
package br.edu.ifpr.revend.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Lenovo
 */
public class Conect {
    private static final String URL = "jdbc:mysql://localhost:3306/revenda";
    private static final String USUARIO = "root";
    private static final String SENHA = "katia67";
    private static final String DRIVER = "com.mysql.jdbc.Driver";
    
    private static Connection con = null;
    public static Connection getConect() throws SQLException{
        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Coneção com o banco realizada");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("Erro de Driver ->" + e);
        } catch(SQLException e){
            System.out.println("Erro SQL ->" + e);
        }
        return con;
    }
}
