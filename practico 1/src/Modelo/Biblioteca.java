package Modelo;

public class Biblioteca {
    private Libro[] libros;

    public Biblioteca(Libro l1, Libro l2,Libro l3) {
        this.libros = new Libro[]{l1, l2, l3};
    }


    public void prestarLibro(String titulo) {
        boolean encontrado = false;
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                libro.prestar();
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("El libro '" + titulo + "' no se encuentra en esta biblioteca.");
        }
    }

    public void mostrarDisponibles() {
        System.out.println("Libros Disponibles actualmente");
        boolean hayDisponibles = false;
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println("- " + libro.getTitulo());
                hayDisponibles = true;
            }
        }

        if (!hayDisponibles) {
System.out.println("No hay ningun libro disponible en este momento."); }
    }
}
