package ejercicio2;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Principal {

    private static final int POOL_IMPRESION = 3;
    private static final long PERIODO_MONITOR_MS = 250;
    private static final long ESPERA_FUTURE_MS = 500;

    public static void main(String[] args) {
        System.out.println("=== Ejercicio 2: Laboratorio fotográfico ===");
        System.out.print("Pulsa Enter para lanzar los 6 encargos de prueba: ");
        Entrada.cadena();

        AtomicInteger contadorCompletados = new AtomicInteger(0);
        List<Encargo> encargos = crearEncargosPrueba();
        Map<Encargo, Future<Justificante>> futuros = new LinkedHashMap<>();

        ExecutorService pool = Executors.newFixedThreadPool(POOL_IMPRESION);
        for (Encargo encargo : encargos) {
            Future<Justificante> future = pool.submit(new TareaImpresion(encargo, contadorCompletados));
            futuros.put(encargo, future);
        }
        pool.shutdown();

        List<Justificante> completados = Collections.synchronizedList(new ArrayList<>());
        List<String> fallidos = Collections.synchronizedList(new ArrayList<>());
        Map<Encargo, Boolean> informados = Collections.synchronizedMap(new LinkedHashMap<>());
        for (Encargo encargo : encargos) {
            informados.put(encargo, false);
        }

        AtomicBoolean monitorActivo = new AtomicBoolean(true);
        ScheduledExecutorService monitor = Executors.newSingleThreadScheduledExecutor();

        monitor.scheduleAtFixedRate(() -> {
            if (!monitorActivo.get()) {
                return;
            }

            System.out.println("[Monitor] Encargos completados hasta ahora: " + contadorCompletados.get());

            List<Integer> pendientes = new ArrayList<>();

            for (Map.Entry<Encargo, Future<Justificante>> entrada : futuros.entrySet()) {
                Encargo encargo = entrada.getKey();
                if (informados.get(encargo) == true) {
                    continue;
                }

                Future<Justificante> future = entrada.getValue();
                try {
                    Justificante justificante = future.get(ESPERA_FUTURE_MS, TimeUnit.MILLISECONDS);
                    completados.add(justificante);
                    informados.put(encargo, true);
                    System.out.println("[Monitor] " + justificante);
                } catch (TimeoutException e) {
                    pendientes.add(encargo.getId());
                } catch (ExecutionException e) {
                    Throwable causa = e.getCause();
                    String mensaje = "Encargo " + encargo.getId() + " fallido: "
                            + (causa != null ? causa.getMessage() : e.getMessage());
                    fallidos.add(mensaje);
                    informados.put(encargo, true);
                    System.err.println("[Monitor] " + mensaje);
                    if (causa != null) {
                        System.err.println("[Monitor] Causa: " + causa);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    monitorActivo.set(false);
                    return;
                }
            }

            if (!pendientes.isEmpty()) {
                System.out.println("[Monitor] Pendientes (timeout): " + pendientes);
            }

            if (pool.isTerminated()) {
                for (Map.Entry<Encargo, Future<Justificante>> entrada : futuros.entrySet()) {
                    Encargo encargo = entrada.getKey();
                    if (informados.get(encargo) == true) {
                        continue;
                    }
                    try {
                        Justificante justificante = entrada.getValue().get();
                        completados.add(justificante);
                        informados.put(encargo, true);
                        System.out.println("[Monitor] " + justificante);
                    } catch (ExecutionException e) {
                        Throwable causa = e.getCause();
                        String mensaje = "Encargo " + encargo.getId() + " fallido: "
                                + (causa != null ? causa.getMessage() : e.getMessage());
                        fallidos.add(mensaje);
                        informados.put(encargo, true);
                        System.err.println("[Monitor] " + mensaje);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        monitorActivo.set(false);
                        return;
                    }
                }
                monitorActivo.set(false);
            }
        }, 0, PERIODO_MONITOR_MS, TimeUnit.MILLISECONDS);

        try {
            if (!pool.awaitTermination(30, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
            Thread.sleep(PERIODO_MONITOR_MS * 3); // por si el monitor va justo detrás
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            pool.shutdownNow();
            System.err.println("ERROR: El hilo principal ha sido interrumpido.");
        } finally {
            monitorActivo.set(false);
            monitor.shutdownNow();
        }

        mostrarInformeFinal(completados, fallidos, encargos.size());
    }

    private static List<Encargo> crearEncargosPrueba() {
        List<Encargo> lista = new ArrayList<>();
        lista.add(new Encargo(1, 10, 25, 400));
        lista.add(new Encargo(2, 5, 40, 900));
        lista.add(new Encargo(3, 8, 30, 500));
        lista.add(new Encargo(4, 12, 20, 1200)); // este falla
        lista.add(new Encargo(5, 3, 100, 300));
        lista.add(new Encargo(6, 7, 35, 700));
        return lista;
    }

    private static void mostrarInformeFinal(List<Justificante> completados, List<String> fallidos, int total) {
        System.out.println();
        System.out.println("========== INFORME FINAL ==========");
        System.out.println("Encargos enviados: " + total);
        System.out.println("Completados: " + completados.size());

        int costeTotal = 0;
        for (Justificante j : completados) {
            System.out.println("  - " + j);
            costeTotal += j.getImporteTotalCentimos();
        }
        System.out.println("Coste total (céntimos): " + costeTotal);
        System.out.println("Coste total (euros): " + (costeTotal / 100.0));

        System.out.println("Fallidos: " + fallidos.size());
        for (String f : fallidos) {
            System.out.println("  - " + f);
        }
        System.out.println("===================================");
    }
}
