public class Factura {

    int numeroFactura;
    String fecha;
    Cliente cliente; // Aquí conectamos la clase Cliente
    double totalPagar;

    // Constructor
    public Factura(int numeroFactura, String fecha, Cliente cliente, double totalPagar) {
        this.numeroFactura = numeroFactura;
        this.fecha = fecha;
        this.cliente = cliente;
        this.totalPagar = totalPagar;
    }

    // Método para mostrar los detalles de la venta
    public void mostrarDatos() {
        System.out.println("====== FACTURA N° " + numeroFactura + " ======");
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + cliente.nombre); // Accedemos al nombre del cliente
        System.out.println("Total a pagar: $" + totalPagar);
        System.out.println("===============================");
    }
}