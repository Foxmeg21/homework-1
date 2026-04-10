package Modelo;

public class Libro {
    private String titulo;
    private String autor;
    private boolean disponible;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public void prestar() {
        if (disponible) {
            disponible = false;
            System.out.println("El libro '" + titulo + "' ha sido prestado con exito.");
        } else {
            System.out.println("Error: El libro '" + titulo + "' ya se encuentra prestado.");
        }
    }

    public void devolver() {
        if (!disponible) {
            disponible = true;
            System.out.println("Gracias por devolver '" + titulo + "'. Ahora esta disponible.");
        } else {
            System.out.println("El libro '" + titulo + "' ya estaba en la biblioteca.");
        }
    }

    public void mostrarEstado() {
        String estado = disponible ? "Disponible" : "Prestado";
        System.out.println("Modelo.Libro: " + titulo + " | Autor: " + autor + " | Estado: " + estado);
    }

    public String getTitulo() {
        return this.titulo;
    }

    public boolean isDisponible() {
        return this.disponible;
    }

}
