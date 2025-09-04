package tp3_poo;

public class TP3_POO {
    public static void main(String[] args) {
        System.out.println("==== 1) Estudiante ====");
        Estudiante e1 = new Estudiante("Jonathan", "Franco", "Programación II", 7.5);
        e1.mostrarInfo();
        e1.subirCalificacion(1.0);
        e1.bajarCalificacion(3.0);
        e1.mostrarInfo();

        System.out.println("\n==== 2) Mascota ====");
        Mascota m1 = new Mascota("Kira", "Perro", 3);
        m1.mostrarInfo();
        m1.cumplirAnios();
        m1.mostrarInfo();

        System.out.println("\n==== 3) Libro ====");
        Libro l1 = new Libro("El Principito", "A. de Saint-Exupéry", 1943);
        l1.mostrarInfo();
        l1.setAnioPublicacion(3000); // inválido
        l1.setAnioPublicacion(2000); // válido
        l1.mostrarInfo();

        System.out.println("\n==== 4) Gallinas ====");
        Gallina g1 = new Gallina(1, 10);
        Gallina g2 = new Gallina(2, 8);
        g1.envejecer();
        g1.ponerHuevo();
        g2.ponerHuevo();
        g1.mostrarEstado();
        g2.mostrarEstado();

        System.out.println("\n==== 5) Nave Espacial ====");
        NaveEspacial nave = new NaveEspacial("Andrómeda", 50, 100);
        nave.mostrarEstado();
        nave.avanzar(40);          // prueba avance
        nave.recargarCombustible(30);
        nave.avanzar(20);          // ahora sí
        nave.despegar();
        nave.mostrarEstado();
    }
}
