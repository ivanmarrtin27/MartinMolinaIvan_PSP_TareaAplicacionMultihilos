package ejercicio2;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TareaImpresion implements Callable<Justificante> {

    private final Encargo encargo;
    private final AtomicInteger contadorCompletados;

    public TareaImpresion(Encargo encargo, AtomicInteger contadorCompletados) {
        if (encargo == null) {
            throw new IllegalArgumentException("ERROR: El encargo no puede ser nulo.");
        }
        if (contadorCompletados == null) {
            throw new IllegalArgumentException("ERROR: El contador no puede ser nulo.");
        }
        this.encargo = encargo;
        this.contadorCompletados = contadorCompletados;
    }

    @Override
    public Justificante call() throws InterruptedException {
        String hilo = Thread.currentThread().getName();

        if (encargo.getNumeroFotos() <= 0 || encargo.getPrecioPorFotoCentimos() <= 0) {
            throw new IllegalArgumentException(
                    "Encargo " + encargo.getId() + " no válido: fotos o precio incorrectos.");
        }

        if (encargo.getId() == 4) { // este lo hago fallar
            throw new IllegalStateException(
                    "No se ha podido imprimir el encargo " + encargo.getId() + ": error en la impresora.");
        }

        System.out.println("[" + hilo + "] Imprimiendo encargo " + encargo.getId() + "...");

        Thread.sleep(encargo.getDuracionMs());

        int importe = encargo.calcularImporteCentimos();
        Justificante justificante = new Justificante(encargo.getId(), importe, hilo);

        contadorCompletados.incrementAndGet();

        System.out.println("[" + hilo + "] Encargo " + encargo.getId() + " terminado. Importe: "
                + importe + " céntimos.");

        return justificante;
    }
}
