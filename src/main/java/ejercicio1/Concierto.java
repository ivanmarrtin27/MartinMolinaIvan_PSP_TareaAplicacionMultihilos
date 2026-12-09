package ejercicio1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Concierto {

    private final int aforo;
    private final List<Entrada> entradasVendidas;

    public Concierto(int aforo) {
        if (aforo <= 0) {
            throw new IllegalArgumentException("ERROR: El aforo debe ser positivo.");
        }
        this.aforo = aforo;
        this.entradasVendidas = new ArrayList<>();
    }

    public int getAforo() {
        return aforo;
    }

    public List<Entrada> getEntradasVendidas() {
        synchronized (this) {
            return Collections.unmodifiableList(new ArrayList<>(entradasVendidas));
        }
    }

    public synchronized int getLocalidadesRestantes() {
        return aforo - entradasVendidas.size();
    }

    public synchronized int getTotalVendido() {
        return entradasVendidas.size();
    }

    // vende el bloque entero o no vende nada
    public synchronized List<Entrada> venderEntradas(Cliente cliente, String taquilla) {
        if (cliente == null) {
            throw new IllegalArgumentException("ERROR: El cliente no puede ser nulo.");
        }
        if (taquilla == null || taquilla.isBlank()) {
            throw new IllegalArgumentException("ERROR: La taquilla no puede estar vacía.");
        }

        int pedidas = cliente.getNumeroEntradas();
        if (pedidas > getLocalidadesRestantes()) {
            return List.of();
        }

        List<Entrada> vendidas = new ArrayList<>(pedidas);
        for (int i = 0; i < pedidas; i++) {
            int numero = entradasVendidas.size() + 1;
            Entrada entrada = new Entrada(numero, cliente.getNombre(), taquilla);
            entradasVendidas.add(entrada);
            vendidas.add(entrada);
        }
        return vendidas;
    }
}
