public class EmpleadoPorHoras extends Empleado {
    private double horas;
    
    
    public EmpleadoPorHoras(String nombre, double sueldo, double horas) {
        super(nombre, sueldo);
        this.horas = horas;
    }
    
   
    public double getHoras() {
        return horas;
    }
    
   
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Horas: " + horas);
    }
}
