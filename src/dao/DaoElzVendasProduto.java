/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import bean.ElzVendasProduto;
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
public class DaoElzVendasProduto {
    
    
     public void insert(Object object) {
        ElzVendasProduto elzVendasProduto = (ElzVendasProduto) object;

        try {
            Class.forName("com.mysql.jdbc.Driver");

            String url = "jdbc:mysql://10.7.0.51:33062/db_enzo_zadra";
            String user = "enzo_zadra";
            String password = "enzo_zadra";

            Connection cnt = DriverManager.getConnection(url, user, password);

            String sql = "insert into elz_usuarios values (?,?,?,?,?)";

            PreparedStatement pst = cnt.prepareStatement(sql);

            pst.setInt(1, elzVendasProduto.getElzIdVendasProduto());
            pst.setInt(2, elzVendasProduto.getElzIdProduto());
            pst.setInt(3, elzVendasProduto.getElzIdVenda());
            pst.setInt(4, elzVendasProduto.getElzQuantidade());
            pst.setDouble(5, elzVendasProduto.getElzPreco());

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
