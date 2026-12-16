public class Main {

    public static void main(String[] args) {
        
        System.out.println("=== Sistema ERP Taller y Café ===");
        System.out.println("Cargando módulos...\n");

        // --- 1. Crear 5 Categorías (5 objetos) ---
        Categoria catLubricantes = new Categoria(1, "Lubricantes", "Aceites y fluidos de motor");
        Categoria catFrenos = new Categoria(2, "Frenos", "Líquidos y pastillas");
        Categoria catBebidasCalientes = new Categoria(3, "Bebidas Calientes", "Cafés y aromáticas");
        Categoria catBebidasFrias = new Categoria(4, "Bebidas Frías", "Jugos y gaseosas");
        Categoria catSnacks = new Categoria(5, "Snacks", "Paquetes y galletas");

        // --- 2. Crear 5 Empleados (5 objetos) ---
        Empleado emp1 = new Empleado(101, "Juan Perez", "juan@erp.com", "3001000", "Mecánico Jefe", 3000000);
        Empleado emp2 = new Empleado(102, "Maria Lopez", "maria@erp.com", "3002000", "Barista", 1500000);
        Empleado emp3 = new Empleado(103, "Carlos Ruiz", "carlos@erp.com", "3003000", "Técnico Transmisiones", 2500000);
        Empleado emp4 = new Empleado(104, "Ana Gomez", "ana@erp.com", "3004000", "Cajera", 1400000);
        Empleado emp5 = new Empleado(105, "Luis Diaz", "luis@erp.com", "3005000", "Auxiliar Bodega", 1300000);

        // --- 3. Crear 5 Clientes (5 objetos) ---
        Cliente cli1 = new Cliente(201, "Transportes S.A.", "contacto@trans.com", "3101000", "Flota Empresarial");
        Cliente cli2 = new Cliente(202, "Pedro Martinez", "pedro@correo.com", "3102000", "Independiente");
        Cliente cli3 = new Cliente(203, "Logística Andina", "log@andina.com", "3103000", "Flota Empresarial");
        Cliente cli4 = new Cliente(204, "Diana Torres", "diana@correo.com", "3104000", "Cafetería Mostrador");
        Cliente cli5 = new Cliente(205, "Agro Envíos", "envios@agro.com", "3105000", "Flota Empresarial");

        // --- 4. Crear 5 Vehículos (5 objetos) ---
        Vehiculo v1 = new Vehiculo("ABC-123", "Kenworth", 2022, 5);
        Vehiculo v2 = new Vehiculo("XYZ-987", "Freightliner", 2018, 4);
        Vehiculo v3 = new Vehiculo("LMN-456", "International", 2020, 5);
        Vehiculo v4 = new Vehiculo("RST-321", "Volvo", 2023, 3);
        Vehiculo v5 = new Vehiculo("UVW-654", "Mack", 2015, 4);

        // --- 5. Crear 5 Servicios de Taller (5 objetos) ---
        ServicioTaller serv1 = new ServicioTaller(301, "Cambio de Aceite Caja", 250000, 2);
        ServicioTaller serv2 = new ServicioTaller(302, "Ajuste de Transmisión", 800000, 6);
        ServicioTaller serv3 = new ServicioTaller(303, "Revisión de Frenos", 150000, 1);
        ServicioTaller serv4 = new ServicioTaller(304, "Engrase General", 120000, 2);
        ServicioTaller serv5 = new ServicioTaller(305, "Escáner Electrónico", 100000, 1);

        // --- 6. Crear 5 Productos Lubricantes (5 objetos) ---
        ProductoLubricante lub1 = new ProductoLubricante("Mobil Delvac 15W40", 120000, catLubricantes, 50, "Mobil", 401);
        ProductoLubricante lub2 = new ProductoLubricante("Shell Rotella", 135000, catLubricantes, 30, "Shell", 402);
        ProductoLubricante lub3 = new ProductoLubricante("Chevron Ursa", 115000, catLubricantes, 40, "Chevron", 403);
        ProductoLubricante lub4 = new ProductoLubricante("Líquido Frenos DOT4", 35000, catFrenos, 100, "Bosch", 404);
        ProductoLubricante lub5 = new ProductoLubricante("Refrigerante Heavy Duty", 45000, catLubricantes, 60, "Prestone", 405);

        // --- 7. Crear 5 Productos Café (5 objetos) ---
        ProductoCafe cafe1 = new ProductoCafe("Tinto Tradicional", 2500, catBebidasCalientes, 100, "Café Quindío");
        ProductoCafe cafe2 = new ProductoCafe("Cappuccino", 4500, catBebidasCalientes, 50, "Café Quindío");
        ProductoCafe cafe3 = new ProductoCafe("Jugo Natural Mota", 4000, catBebidasFrias, 30, "Frutas Locales");
        ProductoCafe cafe4 = new ProductoCafe("Empanada Horno", 3500, catSnacks, 40, "Panadería Doña Rosa");
        ProductoCafe cafe5 = new ProductoCafe("Agua Embotellada", 2000, catBebidasFrias, 80, "Cristal");

        // --- 8. Crear 5 Facturas (5 objetos) ¡CON CÁLCULOS REALES! ---
        Factura fac1 = new Factura(1001, "27-05-2026", cli1, (serv1.costo + lub1.precio)); 
        Factura fac2 = new Factura(1002, "27-05-2026", cli2, serv2.costo); 
        Factura fac3 = new Factura(1003, "27-05-2026", cli4, (cafe1.precio + cafe4.precio)); 
        Factura fac4 = new Factura(1004, "27-05-2026", cli3, serv3.costo); 
        Factura fac5 = new Factura(1005, "27-05-2026", cli5, serv4.costo); 

        // --- IMPRESIÓN DE PRUEBA GENERAL ---
        System.out.println("\n--- REGISTROS CREADOS CON ÉXITO: 40 OBJETOS ---");
        
        System.out.println("\n=== EJEMPLO 1: VENTA DE TALLER (Transmisión) ===");
        cli2.mostrarDatos();
        v2.mostrarDatos();
        serv2.mostrarDatos(); 
        fac2.mostrarDatos();  

        System.out.println("\n=== EJEMPLO 2: VENTA DE CAFETERÍA (Tinto y Empanada) ===");
        cli4.mostrarDatos();
        cafe1.mostrarDatos(); 
        cafe4.mostrarDatos(); 
        fac3.mostrarDatos();  

        System.out.println("\n=== EJEMPLO 3: SERVICIO CON LUBRICANTE ===");
        cli1.mostrarDatos();
        serv1.mostrarDatos(); 
        lub1.mostrarDatos();  
        fac1.mostrarDatos();  

        System.out.println("\n¡Sistema listo y operando al 100%!");
    }
}