/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.ElzClientes;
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
public class DaoElzClientes {
          
    public void insert(Object object) {
          ElzClientes elzClientes = (ElzClientes) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_enzo_zadra";
            String user = "enzo_zadra";
            String password = "enzo_zadra";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into elz_usuarios values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);
            
            pst.setInt(1, elzClientes. getElzIdCliente());
            pst.setString(2, elzClientes.getElzNome());
            pst.setString(3, elzClientes.getElzCpf());
            pst.setString(4, elzClientes.getElzRg());
            pst.setDate(5, null);
            pst.setString(6, elzClientes.getElzEmail());
            pst.setString(7, elzClientes.getElzSenha());
            pst.setString(8, elzClientes.getElzTelefone());
            pst.setString(9, elzClientes.getElzCep());
            pst.setString(10, elzClientes.getElzEndereco());
            pst.setString(11, elzClientes.getElzBairro());
            pst.setString(12, elzClientes.getElzCidade());
            pst.setString(13, elzClientes.getElzEstado());
            pst.setDate(14, null);
            pst.setString(15, elzClientes.getElzAtivo());

            pst.executeUpdate();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    public Object list(int id) {
        return null;
    }

  
    public Object listAll() {
        return null;
    }

    private static class JdbcElzCrud {

        public JdbcElzCrud() {
        }
    }
}