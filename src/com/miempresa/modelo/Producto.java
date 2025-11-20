package com.miempresa.modelo;

import java.math.BigDecimal; 

/**
 * Clase de modelo (POJO) para la tabla productos.
 * Contiene los getters y setters necesarios para el CRUD.
 */
public class Producto {
    private int productoId;
    private String nombre;
    private String descripcion;
    private BigDecimal precio; 
    private int stock;
    private String imagenUrl; // Añadido según tu esquema SQL
    private int categoriaId;

    // Constructor vacío
    public Producto() {}

    // Constructor para la creación (sin ID)
    public Producto(String nombre, String descripcion, BigDecimal precio, int stock, int categoriaId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoriaId = categoriaId;
    }
    
    // --- Getters y Setters ---

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    // MÉTODOS QUE ESTABAN EN ROJO:
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
    
    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }
}