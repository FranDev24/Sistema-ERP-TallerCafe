public class ServicioTaller {

    // Atributos del servicio
    int codigoServicio;
    String tipoReparacion; // Ej: Desmonte de caja de transmisión, Cambio aceite de frenos
    double costo;
    int horasEstimadas;

    // Constructor
    public ServicioTaller(int codigoServicio, String tipoReparacion, double costo, int horasEstimadas) {
        this.codigoServicio = codigoServicio;
        this.tipoReparacion = tipoReparacion;
        this.costo = costo;
        this.horasEstimadas = horasEstimadas;
    }

    // Método para mostrar datos
    public void mostrarDatos() {
        System.out.println("-- SERVICIO TÉCNICO --");
        System.out.println("Código de Servicio: " + codigoServicio);
        System.out.println("Tipo de Reparación: " + tipoReparacion);
        System.out.println("Costo del Servicio: $" + costo);
        System.out.println("Tiempo Estimado: " + horasEstimadas + " horas");
        System.out.println("------------------------");
    }
}