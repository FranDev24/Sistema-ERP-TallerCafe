public class Vehiculo {

    // Atributos del vehículo
    String placa;
    String marca; // Ej: Kenworth, Freightliner, International
    int modelo;
    int numEjes;

    // Constructor
    public Vehiculo(String placa, String marca, int modelo, int numEjes) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.numEjes = numEjes;
    }

    // Método para mostrar datos
    public void mostrarDatos() {
        System.out.println("-- DATOS DEL VEHÍCULO --");
        System.out.println("Placa: " + placa);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo (Año): " + modelo);
        System.out.println("Número de Ejes: " + numEjes);
        System.out.println("------------------------");
    }
}