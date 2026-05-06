package com.tienda.modelo;

public class Producto {
    // Creo una variable estática que se comparte por todos los objetos para generar IDs únicos
    private static int contadorId = 1; 

    // Atributos encapsulados
    private int id;
    private String nombre;
    protected double precio; // protected para que las clases hijas puedan usarlo
    private int stock;

    // Constructor
    public Producto(String nombre, double precio, int stock) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y Setters con validación
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    
    // método getPrecio 
    public double getPrecio() { return precio; } 
    
    public void setPrecio(double precio) {
        if (precio > 0) this.precio = precio;
    }

    public int getStock() { return stock; }
    
    public void setStock(int stock) {
        if (stock >= 0) this.stock = stock;
    }

    // Método para reducir stock
    public void reducirStock(int cantidad) throws Exception {
        if (cantidad > this.stock) {
            throw new Exception("Stock insuficiente para " + this.nombre);
        }
        this.stock -= cantidad;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | Precio: $%.2f | Stock: %d", id, nombre, getPrecio(), stock);
    }
}