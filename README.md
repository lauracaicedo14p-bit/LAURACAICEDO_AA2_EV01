EL PROVEEDOR — Sistema de gestión de pedidos

Este proyecto corresponde a la evidencia GA7-220501096-AA2-EV01 y está desarrollado en Java con Maven utilizando conexión a base de datos MySQL por medio de JDBC.

Incluye las funcionalidades básicas de CRUD (crear, consultar, actualizar y eliminar) para:

Productos

Clientes

Pedidos

🚀 Requisitos de instalación

Java JDK 17 o superior

Maven 3.8+

MySQL Server + MySQL Workbench

(Opcional) Visual Studio Code con las extensiones:

Extension Pack for Java

Maven for Java

Debugger for Java

⚙️ Configuración de la base de datos

Abrir MySQL Workbench.

Ejecutar el script incluido en el proyecto:

el_proveedor.sql


Esto creará la base de datos el_proveedor con sus tablas (productos, clientes, pedidos) y datos de ejemplo.

Crear el usuario de conexión (si no existe):

CREATE USER IF NOT EXISTS 'el_proveedor_user'@'localhost' IDENTIFIED BY 'Laura2025*';
GRANT ALL PRIVILEGES ON el_proveedor.* TO 'el_proveedor_user'@'localhost';
FLUSH PRIVILEGES;

🖥️ Ejecución en consola

En la carpeta raíz del proyecto:

mvn clean compile exec:java


Esto mostrará en consola:

Listado de productos.

Inserción de un cliente de prueba.

Registro de un pedido.

Listado detallado de pedidos.

📝 Ejecución en Visual Studio Code

Abrir VS Code → File > Open Folder… → seleccionar la carpeta del proyecto.

Instalar las extensiones recomendadas para Java y Maven.

Opción 1: clic derecho en Main.java → Run Java.

Opción 2: usar la vista de Maven (icono “M” en la barra lateral) → Lifecycle > compile, luego en Plugins > exec > java.

📦 Entrega del proyecto

El proyecto puede entregarse de dos formas:

Enlace del repositorio público en GitHub:

https://github.com/lauracaicedo14p-bit/LAURACAICEDO_AA2_EV01


Archivo ZIP comprimido con toda la carpeta del proyecto.