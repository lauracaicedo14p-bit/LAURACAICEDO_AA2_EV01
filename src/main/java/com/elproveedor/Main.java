package com.elproveedor;

import com.elproveedor.config.DatabaseConnection;
import com.elproveedor.dao.ClienteDAO;
import com.elproveedor.dao.PedidoDAO;
import com.elproveedor.dao.ProductoDAO;
import com.elproveedor.model.Cliente;
import com.elproveedor.model.Producto;
import com.elproveedor.model.Pedido;

import java.sql.*;
import java.util.List;

public class Main {
 public static void main(String[] args) {
     System.out.println("Iniciando pruebas...");
     ProductoDAO productoDAO = new ProductoDAO();
     ClienteDAO clienteDAO = new ClienteDAO();
     PedidoDAO pedidoDAO = new PedidoDAO();

     // 1) Listar productos base
     List<Producto> productos = productoDAO.listar();
     for (Producto p : productos) {
         System.out.println(p);
     }

     // 2) Insertar un cliente de prueba (si no existe)
     Cliente nuevo = new Cliente("Prueba Cliente", "3000000000", "Sin dirección");
     int clienteId = clienteDAO.insertar(nuevo);
     if (clienteId > 0) {
         System.out.println("✅ Cliente insertado: id=" + clienteId);
     } else {
         System.out.println("ℹ️ No se insertó cliente (quizá ya existe).");
         // Tomar uno existente
         try (Connection con = DatabaseConnection.getConnection();
              PreparedStatement ps = con.prepareStatement("SELECT id FROM clientes ORDER BY id LIMIT 1");
              ResultSet rs = ps.executeQuery()) {
             if (rs.next()) clienteId = rs.getInt(1);
         } catch (SQLException e) {
             System.out.println("Error obteniendo cliente existente: " + e.getMessage());
         }
     }

     // 3) Crear un pedido de prueba para el primer producto
     if (!productos.isEmpty() && clienteId > 0) {
         Producto primero = productos.get(0);
         int cantidad = 2;
         double total = primero.getPrecio() * cantidad;
         Pedido pedido = new Pedido(clienteId, primero.getId(), cantidad, total);
         int pedidoId = pedidoDAO.insertar(pedido);
         if (pedidoId > 0) {
             System.out.println("✅ Pedido registrado: id=" + pedidoId);
         } else {
             System.out.println("ℹ️ No se registró pedido.");
         }
     }

     // 4) Listar pedidos detallados
     System.out.println("\nPedidos:");
     for (String linea : pedidoDAO.listarDetallado()) {
         System.out.println(linea);
     }
 }
}