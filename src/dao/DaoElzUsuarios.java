/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.ElzUsuarios;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author u08059751107
 */
        
public class DaoElzUsuarios extends DaoElzAbstract {

    @Override
    public void insert(Object object) {
        ElzUsuarios elzUsuarios = (ElzUsuarios) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_enzo_zadra";
            String user = "enzo_zadra";
            String password = "enzo_zadra";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into elz_usuarios values (?,?,?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, elzUsuarios.getElzIdUsuarios());
            pst.setString(2, elzUsuarios.getElzNome());
            pst.setString(3, elzUsuarios.getElzApelido());
            pst.setString(4, elzUsuarios.getElzCpf());
            pst.setDate(5, null);
            pst.setInt(6, elzUsuarios.getElzNivel());
            pst.setString(7, elzUsuarios.getElzSenha());
            pst.setString(8, elzUsuarios.getElzAtivo());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    @Override
    public Object list(int id) {
        return null;
    }

  
    @Override
    public Object listAll() {
        return null;
    }

    private static class JdbcElzCrud {

        public JdbcElzCrud() {
        }
    }
}