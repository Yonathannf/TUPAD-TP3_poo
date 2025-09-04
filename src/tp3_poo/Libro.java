package tp3_poo;

import java.time.Year;

public final class Libro {
    private final String titulo;
    private final String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion); // validación
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnioPublicacion() { return anioPublicacion; }

    public void setAnioPublicacion(int anio) {
        int anioActual = Year.now().getValue();
        if (anio < 1450 || anio > anioActual) {
            System.out.println("Año inválido (" + anio + "). Debe estar entre 1450 y " + anioActual + ".");
            return;
        }
        this.anioPublicacion = anio;
    }

    public void mostrarInfo() {
        System.out.println("Libro: " + titulo + " - " + autor + " (" + anioPublicacion + ")");
        System.out.println("-------------------------------------");
    }
}

