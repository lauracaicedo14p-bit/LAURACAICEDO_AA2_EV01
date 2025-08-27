package com.elproveedor.dao;

import com.elproveedor.config.DatabaseConnection;
import com.elproveedor.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

 public List<Producto> listar() {
     List<Producto> lista = new ArrayList<>();
     String sql = "SELECT id, nombre, precio FROM productos ORDER BY id";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql);
          ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
             lista.add(new Producto(
                     rs.getInt("id"),
                     rs.getString("nombre"),
                     rs.getDouble("precio")
             ));
         }
     } catch (SQLException e) {
         System.out.println("Error listar productos: " + e.getMessage());
     }
     return lista;
 }

 public int insertar(Producto p) {
     String sql = "INSERT INTO productos(nombre, precio) VALUES (?, ?)";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
         ps.setString(1, p.getNombre());
         ps.setDouble(2, p.getPrecio());
         ps.executeUpdate();
         try (ResultSet keys = ps.getGeneratedKeys()) {
             if (keys.next()) return keys.getInt(1);
         }
     } catch (SQLException e) {
         System.out.println("Error insertar producto: " + e.getMessage());
     }
     return 0;
 }

 public boolean actualizar(Producto p) {
     String sql = "UPDATE productos SET nombre=?, precio=? WHERE id=?";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setString(1, p.getNombre());
         ps.setDouble(2, p.getPrecio());
         ps.setInt(3, p.getId());
         return ps.executeUpdate() > 0;
     } catch (SQLException e) {
         System.out.println("Error actualizar producto: " + e.getMessage());
         return false;
     }
 }

 public boolean eliminar(int id) {
     String sql = "DELETE FROM productos WHERE id=?";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setInt(1, id);
         return ps.executeUpdate() > 0;
     } catch (SQLException e) {
         System.out.println("Error eliminar producto: " + e.getMessage());
         return false;
     }
 }

 public Producto buscarPorId(int id) {
     String sql = "SELECT id, nombre, precio FROM productos WHERE id=?";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {
         ps.setInt(1, id);
         try (ResultSet rs = ps.executeQuery()) {
             if (rs.next()) {
                 return new Producto(rs.getInt("id"), rs.getString("nombre"), rs.getDouble("precio"));
             }
         }
     } catch (SQLException e) {
         System.out.println("Error buscar producto: " + e.getMessage());
     }
     return null;
 }
}