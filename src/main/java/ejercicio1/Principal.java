package ejercicio1;

import java.util.List;

public class Principal {

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 1: Venta concurrente de entradas ===");
        System.out.print("Introduce el aforo del concierto: ");
        int aforo = org.iesalandalus.programacion.utilidades.Entrada.entero();
        while (aforo <= 0) {
            System.out.print("El aforo debe ser positivo. Inténtalo de nuevo: ");
            aforo = org.iesalandalus.programacion.utilidades.Entrada.entero();
        }

        Concierto concierto = new Concierto(aforo);

        Taquilla taquillaA = new Taquilla("Taquilla-A", concierto);
        Taquilla taquillaB = new Taquilla("Taquilla-B", concierto);
        Taquilla taquillaC = new Taquilla("Taquilla-C", concierto);

        taquillaA.anadirCliente(new Cliente("Ana", 2));
        taquillaA.anadirCliente(new Cliente("Luis", 3));
        taquillaA.anadirCliente(new Cliente("Marta", 1));

        taquillaB.anadirCliente(new Cliente("Pedro", 4));
        taquillaB.anadirCliente(new Cliente("Sofía", 2));
        taquillaB.anadirCliente(new Cliente("Carlos", 5));

        taquillaC.anadirCliente(new Cliente("Elena", 3));
        taquillaC.anadirCliente(new Cliente("Diego", 2));
        taquillaC.anadirCliente(new Cliente("Nuria", 6));

        HiloTaquilla hiloA = new HiloTaquilla(taquillaA);
        Thread hiloB = new Thread(new TaquillaRunnable(taquillaB), taquillaB.getNombre());
        Thread hiloC = new Thread(() -> taquillaC.atenderCola(), taquillaC.getNombre());

        System.out.println("Aforo: " + aforo);
        System.out.println("Arrancando las tres taquillas a la vez...");
        System.out.println();

        hiloA.start();
        hiloB.start();
        hiloC.start();

        try {
            hiloA.join();
            hiloB.join();
            hiloC.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("ERROR: El hilo principal ha sido interrumpido.");
        }

        mostrarInforme(concierto);
    }

    private static void mostrarInforme(Concierto concierto) {
        System.out.println();
        System.out.println("----- Informe de ventas -----");
        List<Entrada> vendidas = concierto.getEntradasVendidas();

        if (vendidas.isEmpty()) {
            System.out.println("No se ha vendido ninguna entrada.");
        } else {
            System.out.println("Listado de entradas vendidas:");
            for (Entrada entrada : vendidas) {
                System.out.println("  - " + entrada);
            }
        }

        System.out.println("Total vendido: " + concierto.getTotalVendido());
        System.out.println("Localidades restantes: " + concierto.getLocalidadesRestantes());
        System.out.println("------------------------------");
    }
}
