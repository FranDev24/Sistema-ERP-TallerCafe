# Sistema ERP: Taller Mecánico y Cafetería

Proyecto académico de Programación Orientada a Objetos en Java. Simula la operación de un establecimiento mixto que combina un taller automotriz y una cafetería: administra categorías, empleados, clientes, vehículos, servicios de taller, lubricantes, productos de cafetería y facturas.

## Funcionalidades

- Gestión integrada de empleados, clientes, vehículos e inventario de lubricantes y productos de cafetería.
- Facturación que calcula el valor de cada venta según los servicios y productos consumidos.
- Modelado con herencia, polimorfismo y composición: `Persona` es la base de `Cliente` y `Empleado`; `Producto` se especializa en `ProductoCafe` y `ProductoLubricante`.
- Escenario de prueba con cuarenta objetos instanciados desde `Main` para simular el negocio.

## Tecnologías

- Java (sin dependencias externas)
- Programación Orientada a Objetos
- Visual Studio Code

## Estructura

```text
Sistema_ERP_TallerCafe/
├── src/            # Código fuente (.java)
│   ├── Categoria.java
│   ├── Cliente.java
│   ├── Empleado.java
│   ├── Factura.java
│   ├── Main.java
│   ├── Persona.java
│   ├── Producto.java
│   ├── ProductoCafe.java
│   ├── ProductoLubricante.java
│   ├── ServicioTaller.java
│   └── Vehiculo.java
└── README.md
```

## Cómo ejecutarlo

Requisitos: JDK 8 o superior (`java` y `javac` en el PATH).

```bash
cd Sistema_ERP_TallerCafe
javac -encoding windows-1252 -d bin src/*.java
java -cp bin Main
```

El programa imprime en consola el resumen del sistema y las facturas generadas para los clientes de prueba.

## Autor

Franchesco David Benavides Muñoz
