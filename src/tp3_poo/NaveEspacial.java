package tp3_poo;

public class NaveEspacial {
    private final String nombre;
    private double combustible;
    private final double CAPACIDAD_MAX;

    public NaveEspacial(String nombre, double combustibleInicial, double capacidadMaxima) {
        this.nombre = nombre;
        this.CAPACIDAD_MAX = capacidadMaxima;
        this.combustible = Math.min(combustibleInicial, CAPACIDAD_MAX);
    }

    public void despegar() {
        System.out.println("La nave " + nombre + " ha despegado.");
    }

    public void avanzar(double distancia) {
        double requerido = distancia * 1.0;
        if (requerido > combustible) {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " unidades.");
            return;
        }
        combustible -= requerido;
        System.out.println("La nave avanzó " + distancia + " unidades. Combustible restante: " + combustible);
    }

    public void recargarCombustible(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida para recargar.");
            return;
        }
        double nuevoNivel = combustible + cantidad;
        if (nuevoNivel > CAPACIDAD_MAX) {
            combustible = CAPACIDAD_MAX;
            System.out.println("Se recargó hasta el máximo (" + CAPACIDAD_MAX + ").");
        } else {
            combustible = nuevoNivel;
            System.out.println("Recarga realizada. Combustible: " + combustible);
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre + " | Combustible: " + combustible + " / " + CAPACIDAD_MAX);
        System.out.println("-------------------------------------");
    }
}

