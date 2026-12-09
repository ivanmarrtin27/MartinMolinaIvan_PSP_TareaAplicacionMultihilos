package ejercicio1;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class Taquilla {

    private final String nombre;
    private final Queue<Cliente> colaClientes;
    private final Concierto concierto;

    public Taquilla(String nombre, Concierto concierto) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("ERROR: El nombre de la taquilla no puede estar vacío.");
        }
        if (concierto == null) {
            throw new IllegalArgumentException("ERROR: El concierto no puede ser nulo.");
        }
        this.nombre = nombre.trim();
        this.concierto = concierto;
        this.colaClientes = new ArrayDeque<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void anadirCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("ERROR: El cliente no puede ser nulo.");
        }
        colaClientes.add(cliente);
    }

    public void atenderCola() {
        String hilo = Thread.currentThread().getName();

        while (!colaClientes.isEmpty()) {
            Cliente cliente = colaClientes.poll();
            System.out.println("[" + hilo + "] Atendiendo a " + cliente.getNombre()
                    + " - pide " + cliente.getNumeroEntradas() + " entrada(s).");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("[" + hilo + "] Atención interrumpida en la taquilla " + nombre + ".");
                return;
            }

            List<Entrada> vendidas = concierto.venderEntradas(cliente, nombre);

            if (vendidas.isEmpty()) {
                System.out.println("[" + hilo + "] Localidades insuficientes para "
                        + cliente.getNombre() + " (pedía " + cliente.getNumeroEntradas() + ").");
            } else {
                StringBuilder numeros = new StringBuilder();
                for (int i = 0; i < vendidas.size(); i++) {
                    if (i > 0) {
                        numeros.append(", ");
                    }
                    numeros.append(vendidas.get(i).getNumero());
                }
                System.out.println("[" + hilo + "] Vendidas a " + cliente.getNombre()
                        + ": entradas nº " + numeros + ".");
            }
        }

        System.out.println("[" + hilo + "] Taquilla " + nombre + " ha terminado la cola.");
    }
}
