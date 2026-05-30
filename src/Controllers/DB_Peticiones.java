package Controllers;

import DAO.RequestDAO;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.*;

public class DB_Peticiones implements RequestDAO {
    ConexionDB conexion = new ConexionDB();
    Connection connection = conexion.Conexion();
    
    // Create
    @Override
    public void NewProducto(String nombre, String descripcion, int cantidad){
        try{
            String sql = "INSERT INTO productos (Nombre_Producto, Descripcion_Producto, Cantidad) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
            System.out.println("El producto se ha añadido correctamente al inventario");
        }catch (SQLException e){
            System.out.println("Ha ocurrido un error en el controlador " + e.getMessage());
        }
    }
    
    // Read
    @Override
    public void ShowProducto(JTable table ){
        DefaultTableModel model = new DefaultTableModel();
        TableRowSorter<TableModel> orderTable = new TableRowSorter<TableModel>(model);
        table.setRowSorter(orderTable);
        String sql = "Select * from productos";
        model.addColumn("ID");
        model.addColumn("Producto");
        model.addColumn("Descripcion");
        model.addColumn("Cantidad");
        table.setModel(model);
        String[] data = new String[4];
        Statement st;
        try{
            st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()){
                data[0] = rs.getString(1);
                data[1] = rs.getString(2);
                data[2] = rs.getString(3);
                data[3] = rs.getString(4);
                model.addRow(data);
            }
        }catch (SQLException e){
            System.out.println("Ha ocurrido un error en el controlador " + e.getLocalizedMessage());
        }
    }

    
    
    // Update
    @Override
    public void UpdateProducto(String nombre, String descripcion, int cantidad, int id){
        try{
            String sql = "UPDATE productos set Nombre_Producto= ?, Descripcion_Producto = ?, Cantidad = ? WHERE idproductos = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setInt(3, cantidad);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("Actualizacion realizada");
        }catch (SQLException e){
            System.out.println("Ha ocurrido un error en el controlador " + e.getLocalizedMessage());
        }
    }
    
    // Delete
    @Override
    public void DeleteProducto(int id){
        try{
            String sql = "DELETE FROM productos WHERE  idproductos = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Eliminacion ejecutada");
        }catch (SQLException e){
            System.out.println("Ha ocurrido un error en el controlador" + e.getMessage());
        }
    }
    
    public Integer LoginUsuario(String usuario, String contrasena){
        Integer rol = null;
        try{
            String sql = "SELECT ID_Rol FROM usuarios WHERE Nombre=? AND Contrasena=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                rol = rs.getInt("ID_Rol");
            }
        }catch (SQLException e){
            System.out.println("Error SQL: " + e.getMessage());
        }
        return null;
    }
    
    public void RegistrarUsuario(String nombre, String contrasena){
        try{
            String sql = "INSERT INTO usuarios (Nombre, Contrasena, ID_Rol) VALUES (?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, contrasena);
            ps.setInt(3, 2); // Rol por defecto
            
            ps.executeUpdate();
            System.out.println("Usuario registrado correctamente");
        }catch (SQLException e){
            System.out.println("Error al registrar: " + e.getMessage());
        }
    }
}
