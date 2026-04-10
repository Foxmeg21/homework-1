package Modelo;

public class empleado {
    private String nombre;
    private double sueldoBase;
    private int horas_trabajo;
    private final double LIMITE_BONO = 50000;
    private final double MONTO_BONO = 5000;

    public empleado(String nombre, double sueldoBase, int horas_trabajo) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horas_trabajo = horas_trabajo;
    }

    public double calcularSueldo() {
        double sueldoFinal = sueldoBase;

        if (sueldoBase < LIMITE_BONO) {
            sueldoFinal += MONTO_BONO;
            System.out.println("Bono aplicado por sueldo bajo");
        }
        return sueldoFinal;
    }
    public void mostrarRecibo() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Horas trabajadas: " + horas_trabajo);
        System.out.println("Sueldo Final: $" + calcularSueldo());
    }
}
