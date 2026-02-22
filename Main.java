public class Main {
    public static void main(String[] args) {
        
        Empleado empleado = new Empleado("Juan García", 2500.00);
        
        
        EmpleadoPorHoras empleadoPorHoras = new EmpleadoPorHoras("María López", 1500.00, 40);
        
        
        System.out.println("=== Información Empleado ===");
        empleado.mostrarInfo();
        
        System.out.println("\n=== Información Empleado Por Horas ===");
        empleadoPorHoras.mostrarInfo();
    }
}
