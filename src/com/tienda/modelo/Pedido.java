package com.tienda.modelo;
import java.util.ArrayList;

import com.tienda.excepciones.StockException;

public class Pedido {
    private static int contadorPedido = 1;
    private int id;
    private ArrayList<LineaPedido> lineas;

    public Pedido() {
        this.id = contadorPedido++;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(Producto producto, int cantidad) {
        lineas.add(new LineaPedido(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido linea : lineas) {
            total += linea.getSubtotal();
        }
        return total;
    }

    public void confirmarPedido() throws StockException {
        //validamos el stock antes de confirmar el pedido
    for (LineaPedido linea : lineas) {
        if (linea.getProducto().getStock() < linea.getCantidad()) {
            // Si algun producto no tiene stock, alarma (Excepción)
            throw new StockException("Stock insuficiente para: " + linea.getProducto().getNombre());
        }

    }
           // Se ejecuta si no hay errores de stock y descontamos.
    for (LineaPedido linea : lineas) {
        int stockActual = linea.getProducto().getStock();
        linea.getProducto().setStock(stockActual - linea.getCantidad());
    }
}

    public void mostrarResumen() {
        System.out.println("\n--- PEDIDO #" + id + " ---");
        for (LineaPedido linea : lineas) {
            System.out.println(linea.toString());
        }
        System.out.println("TOTAL: $" + String.format("%.2f", calcularTotal()));
        System.out.println("-------------------\n");
    }
}