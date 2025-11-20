package proyectoecommercejdbc; // ¡IMPORTANTE! Asegúrate que el nombre del paquete sea correcto

import com.miempresa.dao.ProductoDAO;
import com.miempresa.modelo.Producto;
import com.miempresa.util.ConexionDB;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase principal para probar la Conexión JDBC y el CRUD de la aplicación.
 * Nota: El nombre de esta clase coincide con el nombre de tu proyecto en NetBeans.
 */
public class ProyectoECommerceJDBC {
    
    public static void main(String[] args) {
        
        System.out.println("--- PRUEBA DE CONEXIÓN JDBC (Punto 1) ---");
        // Verifica que la conexión a MySQL esté operativa
        ConexionDB.probarConexion(); 
        System.out.println("----------------------------------------\n");

        ProductoDAO dao = new ProductoDAO();
        int idParaActualizar = 0; // Inicializamos el ID en 0 para que no cause advertencia

        // --- C: CREATE (Crear) ---
        System.out.println("--- 1. CREATE: INSERTAR PRODUCTO ---");
        Producto nuevo = new Producto(
                "Cable USB-C Reforzado", 
                "Cable de carga rápida de 2 metros.", 
                new BigDecimal("12.50"), 
                200, 
                2 // Asume que 2 es una categoria_id válida
        );
        
        if (dao.insertarProducto(nuevo)) {
            System.out.println("✅ Producto de prueba creado exitosamente.");
        } else {
            System.out.println("❌ Falló la creación del producto.");
        }
        
        // --- R: READ (Leer Todos) ---
        System.out.println("\n--- 2. READ: LEER TODOS LOS PRODUCTOS ---");
        List<Producto> lista = dao.obtenerTodosLosProductos();
        if (!lista.isEmpty()) {
            System.out.println("✅ Se encontraron " + lista.size() + " productos en la BD.");
            // 🎯 Usamos el ID del primer elemento de la lista para las siguientes pruebas
            idParaActualizar = lista.get(0).getProductoId(); 
            System.out.println("   Usando el ID " + idParaActualizar + " para las siguientes pruebas.");
        } else {
            System.out.println("❌ No se encontraron productos. Asegúrate de que la BD tenga datos.");
        }
        
        // --- R: READ (Leer Uno) ---
        System.out.println("\n--- 3. READ: LEER PRODUCTO (ID: " + idParaActualizar + ") ---");
        // La variable idParaActualizar ya se usa aquí, ¡adiós advertencia!
        Producto productoLeido = dao.obtenerProductoPorId(idParaActualizar);
        if (productoLeido != null) {
            System.out.println("✅ Producto ID " + idParaActualizar + " encontrado: " + productoLeido.getNombre());
        } else {
            System.out.println("❌ Producto ID " + idParaActualizar + " no encontrado.");
        }
        
        // --- U: UPDATE (Actualizar) ---
        if (productoLeido != null) {
            System.out.println("\n--- 4. UPDATE: AJUSTAR STOCK ---");
            // Cambiamos la descripción y el stock para probar la actualización
            productoLeido.setDescripcion("Cable de carga rápida de 2 metros, ¡STOCK BAJO!"); 
            productoLeido.setStock(10); 
            
            if (dao.actualizarProducto(productoLeido)) {
                System.out.println("✅ Producto ID " + idParaActualizar + " actualizado. Nuevo Stock: 10");
            } else {
                System.out.println("❌ Falló la actualización.");
            }
        }
        
        // --- D: DELETE (Eliminar) ---
        System.out.println("\n--- 5. DELETE: ELIMINAR EL PRODUCTO DE PRUEBA CREADO ---");
        // Intentamos eliminar el item que acabamos de usar en las pruebas
        if (dao.eliminarProducto(idParaActualizar)) { 
            System.out.println("✅ Producto con ID " + idParaActualizar + " eliminado.");
        } else {
            System.out.println("❌ Falló la eliminación. (Puede que el ID no exista o esté referenciado)");
        }
        System.out.println("\n--- FIN DE PRUEBAS (Punto 2) ---");
    }
}