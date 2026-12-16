public class ProductoLubricante extends Producto {
    int stockActual;    // Cantidad disponible en bodega
    String marca;       // Ej: Mobil, Shell, Chevron
    int idProducto;     // Código para el sistema de facturación

    // Fíjate cómo ahora recibe Categoria categoria y se lo pasa al super()
    public ProductoLubricante(String nombre, double precio, Categoria categoria, int stockActual, String marca, int idProducto) {
        super(nombre, precio, categoria);
        this.stockActual = stockActual;
        this.marca = marca;
        this.idProducto = idProducto;
    }

    public void mostrarDatos() {
        System.out.println("-- PRODUCTO: LUBRICANTE --");
        super.mostrarDatos(); // Esto ya imprime el nombre, precio y la categoría
        System.out.println("ID: " + idProducto + " | Marca: " + marca);
        System.out.println("Unidades en Stock: " + stockActual);
        System.out.println("--------------------------");
    }
}