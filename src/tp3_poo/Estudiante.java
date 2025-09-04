package tp3_poo;

public class Estudiante {
    private final String nombre;
    private final String apellido;
    private final String curso;
    private double calificacion;

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public void subirCalificacion(double puntos) {
        if (puntos < 0) return;
        this.calificacion += puntos;
    }

    public void bajarCalificacion(double puntos) {
        if (puntos < 0) return;
        this.calificacion -= puntos;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
        System.out.println("-------------------------------------");
    }
}
