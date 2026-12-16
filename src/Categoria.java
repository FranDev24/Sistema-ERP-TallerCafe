public class Categoria {
    int idCategoria;
    String nombre;
    String descripcion;

    public Categoria(int idCategoria, String nombre, String descripcion) {
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public void mostrarDatos() {
        System.out.println("Categoría: " + nombre + " (ID: " + idCategoria + ")");
    }
}