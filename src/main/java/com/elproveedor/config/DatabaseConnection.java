package com.elproveedor.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
 // Ajusta host/puerto si tu MySQL usa otros valores
 private static final String URL =
     "jdbc:mysql://127.0.0.1:3306/el_proveedor?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";

 // Puedes usar root o el usuario de app (recomendado)
 private static final String USER = "el_proveedor_user";   // o "root"
 private static final String PASSWORD = "Laura2025*";      // cambia si aplica

 public static Connection getConnection() throws SQLException {
     return DriverManager.getConnection(URL, USER, PASSWORD);
 }
}