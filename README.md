# EL PROVEEDOR — Evidencia GA7-220501096-AA2-EV01

Proyecto Maven (JDBC + MySQL) con módulos de **productos, clientes y pedidos** (CRUD).
Incluye script SQL y ejecución por consola con `mvn exec:java`.

## Requisitos
- Java 17+ (tienes Java 24, funciona)
- MySQL Server + Workbench
- Maven (puedes llamar a mvn.cmd con ruta completa)

## Pasos rápidos
1. Importa `el_proveedor.sql` en MySQL Workbench.
2. Edita `src/main/java/com/elproveedor/config/DatabaseConnection.java` con tu usuario/clave.
3. Ejecuta: