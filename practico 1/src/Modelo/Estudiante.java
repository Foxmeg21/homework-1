package Modelo;

public class Estudiante {
        private String Nombre;
        private int Edad;
        private String Grupo;
        private double Promedio;

    public Estudiante(String Nombre, int Edad, String Grupo, double Promedio) {
            this.Nombre = Nombre;
            setEdad(Edad);
            this.Grupo = Grupo;
            setPromedio(Promedio);
        }
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.Edad = edad;
        } else {
            System.out.println("Error: La edad no puede ser negativa (" + edad + ").");
        }
    }

    public double getPromedio() {
        return Promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <=12) {
            this.Promedio = promedio;
        } else {
            System.out.println("Error: El promedio debe estar entre 0 y 12 (" + promedio + ").");
        }

    }

    public String getGrupo() {
        return Grupo;
    }

    public void setGrupo(String grupo) {
        Grupo = grupo;
    }
        public String Aprueba() {
               return (Promedio >= 6.0) ? "Aprobado" : "Reprobado";
        }
        public void mostrarDatos() {
            System.out.println("Modelo.Estudiante: " + Nombre + " | Edad: " + Edad + " | Grupo: " + Grupo + " | Promedio: " + Promedio + " | Aprobacion: " + Aprueba());
        }
    }