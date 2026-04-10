package Modelo;

public class Curso {
    private String nombreCurso;
    private int id_Curso;
    private int num_Inscriptos;
    private Estudiante estudiante;

    public Curso(String nombreCurso, int id_Curso, int num_Inscriptos, Estudiante estudiante) {
        this.nombreCurso = nombreCurso;
        this.id_Curso = id_Curso;
        this.num_Inscriptos = num_Inscriptos;
        this.estudiante = estudiante;
    }
    public int getNum_Inscriptos() {
        return num_Inscriptos;
    }

    public void setNum_Inscriptos(int num_Inscriptos) {
        this.num_Inscriptos = num_Inscriptos;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getId_Curso() {
        return id_Curso;
    }

    public void setId_Curso(int id_Curso) {
        this.id_Curso = id_Curso;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }
    public void mostrarInfoCurso() {
        System.out.println("INFO DEL CURSO");
        System.out.println("ID: " + id_Curso + " | Modelo.Curso: " + nombreCurso + " | Inscriptos: " + num_Inscriptos);
        if (estudiante!= null) {
            System.out.println("Modelo.Estudiante asignado -> ");
            estudiante.mostrarDatos();
        } else {
            System.out.println("No hay estudiante asignado a este curso");
        }
    }
}
