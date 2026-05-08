
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package teste;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

/**
 *
 * @author u08059751107
 */
public class JdbcElzCrud {
    

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url, user, password;
            url = "jdbc:mysql://10.7.0.51:33062/db_enzo_zadra ";
            user = "enzo_zadra";
            password = "enzo_zadra";
            
            Connection cnt;
            cnt = DriverManager.getConnection(url, user, password);
            Statement stm = cnt.createStatement();

            //stm.executeUpdate("insert into elz_usuarios(elz_idusuarios, elz_nome, elz_apelido, elz_cpf) values(508, 'enzo', 'elz', '678888')");

            PreparedStatement pst = cnt.prepareStatement("insert into elz_usuarios"
                    + "(elz_idusuarios,elz_nome, elz_apelido, elz_cpf) values(?,?,?,?)");

            pst.setInt(1, 508);
            pst.setString(2, "enzo");
            pst.setString(3, "Enzudo");
            pst.setString(4, "8765467");
            pst.executeUpdate();
            

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(JdbcElzCrud.class.getName()).log(Level.SEVERE, null, ex);
        }
            
          
        
        System.out.println("Executou");
    }
}

