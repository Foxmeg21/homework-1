import Modelo.*;

public class Main {
    public static void main(String[] args) {
        Estudiante est1 = new Estudiante("Pepe Gonzales", 15, "A", 8.5);
        Estudiante est2 = new Estudiante("Jose Pedro", 16, "B", 9.2);
        Estudiante est3 = new Estudiante("Carlos Perez", 21, "Sistemas", 10.5);
        Curso miCurso = new Curso("Programacion Java", 101, 25, est3);
        CuentaBancaria miCuenta = new CuentaBancaria("Juancito Perez", 500.0);
        CuentaBancaria otraCuenta = new CuentaBancaria("Maria Jose", 500.0);
        producto p1 = new producto("Laptop", 10, 800.0);
        carrito miCarrito = new carrito(p1, 2);
        empleado emp1 = new empleado("Ana Perez", 45000, 160);
        empleado emp2 = new empleado("Jose Ruiz", 70000, 160);
        Libro miLibro = new Libro("Cien años de soledad", "Gabriel Garcia Marquez");
        Libro lib1 = new Libro("El Quijote", "Cervantes");
        Libro lib2 = new Libro("Principito","Saint-Exupery");
        Libro lib3 = new Libro("Java Total","Expertos Java");
        Biblioteca miBiblioteca = new Biblioteca(lib1, lib2, lib3);

        System.out.println("Datos del Estudiante 1:");
        est1.mostrarDatos();

        System.out.println("Datos del Estudiante 2:");
        est2.mostrarDatos();

        System.out.println("Datos del Curso y Estudiante:");
        miCurso.mostrarInfoCurso();

        System.out.println("Saldo actual:");
        miCuenta.mostrarSaldo();
        miCuenta.depositar(200.0);

        //para mostrar el error
        miCuenta.retirar(1000.0);

        miCuenta.retirar(300.0);
        System.out.println("Saldo actual:");
        miCuenta.mostrarSaldo();

        System.out.println("Estados Iniciales");
        miCuenta.mostrarSaldo();
        otraCuenta.mostrarSaldo();

        System.out.println("Iniciando transferencia...");
        miCuenta.transferir(otraCuenta, 400.0);

        System.out.println("Estados Finales");
        miCuenta.mostrarSaldo();
        otraCuenta.mostrarSaldo();

        p1.mostrarInfo();
        p1.vender(3);
        p1.vender(15);
        p1.reponer(5);
        p1.mostrarInfo();
        miCarrito.mostrarResumen();


        emp1.mostrarRecibo();
        System.out.println("------------------------");
        emp2.mostrarRecibo();


        miLibro.mostrarEstado();
        miLibro.prestar();
        miLibro.prestar();
        miLibro.devolver();
        miLibro.mostrarEstado();

        miBiblioteca.mostrarDisponibles();

        System.out.println("Prestando el Principito...");
        miBiblioteca.prestarLibro("Principito");

        miBiblioteca.mostrarDisponibles();
    }
}
