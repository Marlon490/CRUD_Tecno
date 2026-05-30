
package Controllers;
// Importa la libreria de sql
import java.sql.*;

public class ConexionDB {
    // Clase conexion
    // Creacion de conexion
    Connection conn;
    // usrl, usuario y contraseña
    String url = "jdbc:mysql://localhost:3307/tienda";
    String user = "root";
    String pass = "123456789";
    
    public Connection Conexion(){
        // try-catch
        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(url,user,pass);
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
        return conn;
    }
}
