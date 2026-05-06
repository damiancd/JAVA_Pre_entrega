package com.tienda.modelo;

public class ProductoImportado extends Producto {
    private double impuestoAduana = 1.21;

    public ProductoImportado(String nombre, double precio, int stock) {
        super(nombre, precio, stock); // Llama al constructor de Producto
    }

    // POLIMORFISMO: Sobrescribimos el comportamiento de cómo se calcula el precio
    @Override
    public double getPrecio() {
        return super.precio * impuestoAduana; 
    }
}