package com.tienda;

import com.tienda.modelo.*;
import com.tienda.excepciones.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    // guardo nuestros datos en memoria
    private static ArrayList<Producto> inventario = new ArrayList<>();
    private static ArrayList<Pedido> historialPedidos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // datos de prueba (Polimorfismo, mezclo clases)
        inventario.add(new Producto("Café Premium", 5000.0, 20));
        inventario.add(new ProductoImportado("Laptop Gamer", 1500000.0, 5));

        int opcion = 0;
        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpio buffer

                switch (opcion) {
                    case 1: agregarProducto(); break;
                    case 2: listarProductos(); break;
                    case 3: buscarActualizarProducto(); break;
                    case 4: eliminarProducto(); break;
                    case 5: crearPedido(); break;
                    case 6: listarPedidos(); break;
                    case 7: System.out.println("¡Saliendo del sistema..."); break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes ingresar un número.");
                scanner.nextLine(); // Limpio error
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE TIENDA ===");
        System.out.println("1. Agregar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar/Actualizar producto");
        System.out.println("4. Eliminar producto");
        System.out.println("5. Crear un pedido");
        System.out.println("6. Listar pedidos");
        System.out.println("7. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarProducto() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Stock inicial: ");
        int stock = scanner.nextInt();
        
        inventario.add(new Producto(nombre, precio, stock));
        System.out.println("Producto agregado con éxito.");
    }

    private static void listarProductos() {
        if (inventario.isEmpty()) {
            System.out.println("El inventario está vacío.");
            return;
        }
        System.out.println("\n--- INVENTARIO ---");
        for (Producto p : inventario) {
            System.out.println(p.toString());
        }
    }

    private static void buscarActualizarProducto() {
        System.out.print("Ingrese ID del producto a buscar: ");
        int id = scanner.nextInt();
        Producto prod = buscarPorId(id);

        if (prod != null) {
            System.out.println("Encontrado: " + prod.toString());
            System.out.print("¿Desea actualizar el stock? (s/n): ");
            String resp = scanner.next();
            if (resp.equalsIgnoreCase("s")) {
                System.out.print("Nuevo stock: ");
                int nuevoStock = scanner.nextInt();
                prod.setStock(nuevoStock);
                System.out.println("Stock actualizado.");
            }
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private static void eliminarProducto() {
        System.out.print("Ingrese ID del producto a eliminar: ");
        int id = scanner.nextInt();
        Producto prod = buscarPorId(id);
        
        if (prod != null) {
            inventario.remove(prod);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private static void crearPedido() {
        Pedido nuevoPedido = new Pedido();
        boolean agregando = true;

        while (agregando) {
            listarProductos();
            System.out.print("Ingrese ID del producto a comprar (0 para finalizar): ");
            int id = scanner.nextInt();
            if (id == 0) break;

            Producto prod = buscarPorId(id);
            if (prod != null) {
                System.out.print("Cantidad deseada: ");
                int cant = scanner.nextInt();
                nuevoPedido.agregarLinea(prod, cant);
                System.out.println("Agregado al carrito.");
            } else {
                System.out.println("Producto inválido.");
            }
        }

        try {
            nuevoPedido.confirmarPedido();
            historialPedidos.add(nuevoPedido);
            System.out.println("¡Pedido confirmado con éxito!");
            nuevoPedido.mostrarResumen();
        } catch (Exception e) {
            System.out.println("Error al procesar pedido: " + e.getMessage());
            System.out.println("El pedido ha sido cancelado.");
        }
    }

    private static void listarPedidos() {
        if (historialPedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        for (Pedido p : historialPedidos) {
            p.mostrarResumen();
        }
    }

    // Método auxiliar para buscar productos
    private static Producto buscarPorId(int id) {
        for (Producto p : inventario) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}