public class Cliente extends Persona {

    // Atributo específico de Cliente
    String tipoCliente;

    // Constructor que usa super() para heredar de Persona
    public Cliente(int codigo, String nombre, String correo, String telefono, String tipoCliente) {
        super(codigo, nombre, correo, telefono); // Envía los datos al constructor de Persona
        this.tipoCliente = tipoCliente;
    }

    // Método mostrarDatos modificado (Polimorfismo)
    public void mostrarDatos() {
        System.out.println("--CLIENTE--");
        super.mostrarDatos(); // Llama al mostrarDatos de Persona
        System.out.println("Tipo de Cliente: " + tipoCliente);
        System.out.println("------------------------");
    }
}