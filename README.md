Sistema de Gestión de Tienda (Java CLI)
Este proyecto es una aplicación de consola desarrollada en Java diseñada para gestionar el inventario y el procesamiento de pedidos de una tienda. Representa una implementación práctica de los pilares de la Programación Orientada a Objetos (POO) y el manejo de excepciones de negocio.

🚀 Características Principales
Gestión de Inventario (CRUD): Permite agregar, listar, buscar, actualizar y eliminar productos.

Polimorfismo de Precios: Soporte para productos nacionales e importados, aplicando automáticamente impuestos de aduana mediante la sobrescritura de métodos.

Procesamiento de Pedidos: Sistema de carrito de compras que permite seleccionar múltiples productos y cantidades.

Validación de Stock Robusta: Implementación de lógica transaccional que verifica la disponibilidad de existencias antes de confirmar cualquier venta, disparando excepciones personalizadas si es necesario.

Generación de IDs Automática: Uso de atributos estáticos para garantizar identificadores únicos en productos y pedidos.

🛠️ Tecnologías y Conceptos Aplicados
Lenguaje: Java SE.

Paradigma: Programación Orientada a Objetos (Encapsulamiento, Herencia, Polimorfismo y Abstracción).

Colecciones: Uso de ArrayList para la persistencia de datos en memoria.

Manejo de Excepciones: Estructura try-catch para entradas del usuario y excepciones personalizadas para lógica de negocio.

📂 Estructura del Proyecto
El código está organizado en paquetes para asegurar la escalabilidad y el orden del sistema:

Plaintext
SistemaTienda/src/com/tienda
│
├── Main.java                 # Controlador principal e Interfaz de Usuario (CLI)
├── modelo/                   # Entidades de negocio
│   ├── Producto.java         # Clase base (Encapsulamiento)
│   ├── ProductoImportado.java # Especialización (Herencia/Polimorfismo)
│   ├── Pedido.java           # Gestión de lógica de venta
│   └── LineaPedido.java      # Detalle individual de cada ítem del pedido
└── excepciones/              # Manejo de errores específicos
    └── StockException.java   # Excepción personalizada para inventario insuficiente.