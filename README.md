# 🛍️ Proyecto E-Commerce JDBC - Capa de Persistencia

Este proyecto implementa la **capa de persistencia (acceso a datos)** para un módulo de E-Commerce, utilizando Java Database Connectivity (JDBC) para interactuar con una base de datos MySQL.

Se aplica el patrón **Data Access Object (DAO)** para gestionar de manera segura y eficiente las operaciones básicas CRUD (Crear, Leer, Actualizar, Eliminar) sobre la entidad `Producto`.

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Propósito |
| :--- | :--- |
| **Java** | Lenguaje de desarrollo principal. |
| **NetBeans IDE** | Entorno de desarrollo. |
| **MySQL** | Base de datos relacional. |
| **JDBC** | API para la conexión de Java con MySQL. |
| **Patrón DAO** | Arquitectura para separar la lógica de negocio del acceso a datos. |
| **MySQL Connector/J** | Driver para la conexión JDBC. |

---

## 📂 Estructura del Proyecto

El proyecto está organizado en paquetes siguiendo el principio de separación de responsabilidades:

1.  **`proyectoecommercejdbc`**: Contiene la clase principal (`ProyectoECommerceJDBC.java`) utilizada para ejecutar y probar la funcionalidad del CRUD.
2.  **`com.miempresa.modelo`**: Contiene el objeto de negocio (POJO).
    * `Producto.java`: Clase que mapea la tabla `productos` de la base de datos.
3.  **`com.miempresa.dao`**: Contiene la capa de acceso a datos.
    * `ProductoDAO.java`: Implementa la lógica CRUD.
4.  **`com.miempresa.util`**: Contiene clases de utilidad.
    * `ConexionDB.java`: Gestiona la conexión JDBC y las credenciales.

---

## ⚙️ Configuración y Ejecución

Para ejecutar este proyecto localmente, debes seguir los siguientes pasos:

### 1. Configurar la Base de Datos

1.  Asegúrate de que **XAMPP** (o similar) esté corriendo con los servicios de **Apache** y **MySQL** activos.
2.  Crea una base de datos con el nombre **`Propuesta_Proyecto`**.
3.  Ejecuta la siguiente sentencia SQL para crear la tabla de categorías e insertar los datos necesarios para la clave foránea:

    ```sql
    CREATE TABLE IF NOT EXISTS categorias (
        categoria_id INT AUTO_INCREMENT PRIMARY KEY,
        nombre VARCHAR(100) NOT NULL,
        descripcion TEXT
    );

    -- Insertar categorías para evitar errores de clave foránea (el código de prueba usa ID 2)
    INSERT INTO categorias (categoria_id, nombre, descripcion)
    VALUES 
        (1, 'General', 'Productos sin clasificación específica'),
        (2, 'Electrónica', 'Dispositivos, cables y accesorios electrónicos')
    ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);
    ```

### 2. Configurar el Proyecto Java

1.  Abre el proyecto en NetBeans.
2.  Asegúrate de que el archivo **MySQL Connector/J (`.jar`)** esté añadido a las librerías del proyecto.

### 3. Prueba de Funcionalidad

1.  Ejecuta la clase principal: `proyectoecommercejdbc.ProyectoECommerceJDBC`.
2.  La consola mostrará una prueba completa de las 5 operaciones: **Conexión Exitosa**, **CREATE**, **READ (x2)**, **UPDATE**, y **DELETE**.

---

## 👨‍💻 Autor

* **Nombre de Usuario en GitHub:** `BRALEX95`