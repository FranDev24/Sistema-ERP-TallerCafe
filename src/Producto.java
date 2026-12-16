public class Producto {
    String nombre;
    double precio;
    Categoria categoria; // Ahora Producto "tiene una" Categoria

    public Producto(String nombre, double precio, Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public void mostrarDatos() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio);
        categoria.mostrarDatos(); // Llamamos al método de la clase Categoria
    }
}