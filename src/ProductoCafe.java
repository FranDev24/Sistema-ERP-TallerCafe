public class ProductoCafe extends Producto {
    int stockActual;     // Para saber si te queda inventario (ej: café en grano, vasos)
    String proveedor;    // Para saber quién te surte ese producto

    // Fíjate cómo ahora recibe Categoria categoria y se lo pasa al super()
    public ProductoCafe(String nombre, double precio, Categoria categoria, int stockActual, String proveedor) {
        super(nombre, precio, categoria); 
        this.stockActual = stockActual;
        this.proveedor = proveedor;
    }

    public void mostrarDatos() {
        System.out.println("-- PRODUCTO: CAFETERÍA --");
        super.mostrarDatos(); // Esto ya imprime el nombre, precio y la categoría
        System.out.println("Stock: " + stockActual + " unidades");
        System.out.println("Proveedor: " + proveedor);
        System.out.println("-------------------------");
    }
}