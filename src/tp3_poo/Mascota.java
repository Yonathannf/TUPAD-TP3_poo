package tp3_poo;

public class Mascota {
    private final String nombre;
    private final String especie;
    private int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void cumplirAnios() {
        this.edad++;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " años");
        System.out.println("-------------------------------------");
    }
}

