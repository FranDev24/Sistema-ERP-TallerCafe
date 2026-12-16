public class Empleado extends Persona {

    // Atributos específicos de Empleado
    String cargo;
    int salario;

    // Constructor que usa super() para heredar de Persona
    public Empleado(int codigo, String nombre, String correo, String telefono, String cargo, int salario) {
        super(codigo, nombre, correo, telefono); // Envía los datos al constructor de Persona
        this.cargo = cargo;
        this.salario = salario;
    }

    // Método mostrarDatos modificado (Polimorfismo)
    public void mostrarDatos() {
        System.out.println("--EMPLEADO--");
        super.mostrarDatos(); // Llama al mostrarDatos de Persona
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: " + salario);
        System.out.println("------------------------");
    }
}