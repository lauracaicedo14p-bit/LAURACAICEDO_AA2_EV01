package com.elproveedor.dao;

import com.elproveedor.config.DatabaseConnection;
import com.elproveedor.model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

 public int insertar(Pedido p) {
     String sql = "INSERT INTO pedidos(cliente_id, producto_id, cantidad, total) VALUES (?, ?, ?, ?)";
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
         ps.setInt(1, p.getClienteId());
         ps.setInt(2, p.getProductoId());
         ps.setInt(3, p.getCantidad());
         ps.setDouble(4, p.getTotal());
         ps.executeUpdate();
         try (ResultSet keys = ps.getGeneratedKeys()) {
             if (keys.next()) return keys.getInt(1);
         }
     } catch (SQLException e) {
         System.out.println("Error insertar pedido: " + e.getMessage());
     }
     return 0;
 }

 public List<String> listarDetallado() {
     List<String> lista = new ArrayList<>();
     String sql = """
         SELECT p.id, c.nombre AS cliente, pr.nombre AS producto, p.cantidad, p.total, p.fecha
         FROM pedidos p
         JOIN clientes c ON c.id = p.cliente_id
         JOIN productos pr ON pr.id = p.producto_id
         ORDER BY p.id
     """;
     try (Connection con = DatabaseConnection.getConnection();
          PreparedStatement ps = con.prepareStatement(sql);
          ResultSet rs = ps.executeQuery()) {
         while (rs.next()) {
             String linea = String.format(
                 "%d - Cliente: %s - Producto: %s - Cantidad: %d - Total: %.2f - Fecha: %s",
                 rs.getInt("id"),
                 rs.getString("cliente"),
                 rs.getString("producto"),
                 rs.getInt("cantidad"),
                 rs.getDouble("total"),
                 rs.getTimestamp("fecha").toString()
             );
             lista.add(linea);
         }
     } catch (SQLException e) {
         System.out.println("Error listar pedidos: " + e.getMessage());
     }
     return lista;
 }
}