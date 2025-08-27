package com.elproveedor.dao;

import com.elproveedor.config.DatabaseConnection;
import com.elproveedor.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

 public int insertar(Cliente c) {
     String sql = "INSERT INTO clientes(nombre, telefono, direccion) VALUES (?, ?, ?)";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
         ps.setString(1, c.getNombre());
         ps.setString(2, c.getTelefono());
         ps.setString(3, c.getDireccion());
         ps.executeUpdate();
         try (ResultSet keys = ps.getGeneratedKeys()) {
             if (keys.next()) return keys.getInt(1);
         }
     } catch (SQLException e) {
         System.out.println("Error insertar cliente: " + e.getMessage());
     }
     return 0;
 }

 public List<Cliente> listar() {
     List<Cliente> lista = new ArrayList<>();
     String sql = "SELECT id, nombre, telefono, direccion FROM clientes ORDER BY id";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql);
          ResultSet rs = ps.executeQuery()) {
         while (rs.next()) {
             Cliente c = new Cliente(
                     rs.getInt("id"),
                     rs.getString("nombre"),
                     rs.getString("telefono"),
                     rs.getString("direccion")
             );
             lista.add(c);
         }
     } catch (SQLException e) {
         System.out.println("Error listar clientes: " + e.getMessage());
     }
     return lista;
 }

 public boolean actualizar(Cliente c) {
     String sql = "UPDATE clientes SET nombre=?, telefono=?, direccion=? WHERE id=?";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setString(1, c.getNombre());
         ps.setString(2, c.getTelefono());
         ps.setString(3, c.getDireccion());
         ps.setInt(4, c.getId());
         return ps.executeUpdate() > 0;
     } catch (SQLException e) {
         System.out.println("Error actualizar cliente: " + e.getMessage());
         return false;
     }
 }

 public boolean eliminar(int id) {
     String sql = "DELETE FROM clientes WHERE id=?";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setInt(1, id);
         return ps.executeUpdate() > 0;
     } catch (SQLException e) {
         System.out.println("Error eliminar cliente: " + e.getMessage());
         return false;
     }
 }
}