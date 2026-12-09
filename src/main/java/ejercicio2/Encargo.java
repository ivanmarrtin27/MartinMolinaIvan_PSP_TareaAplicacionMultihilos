package ejercicio2;

public class Encargo {

    private final int id;
    private final int numeroFotos;
    private final int precioPorFotoCentimos;
    private final long duracionMs;

    public Encargo(int id, int numeroFotos, int precioPorFotoCentimos, long duracionMs) {
        if (id <= 0) {
            throw new IllegalArgumentException("ERROR: El id tiene que ser mayor que 0.");
        }
        if (numeroFotos <= 0) {
            throw new IllegalArgumentException("ERROR: Tiene que haber al menos una foto.");
        }
        if (precioPorFotoCentimos <= 0) {
            throw new IllegalArgumentException("ERROR: El precio no puede ser 0 o negativo.");
        }
        if (duracionMs <= 0) {
            throw new IllegalArgumentException("ERROR: La duración tiene que ser mayor que 0.");
        }
        this.id = id;
        this.numeroFotos = numeroFotos;
        this.precioPorFotoCentimos = precioPorFotoCentimos;
        this.duracionMs = duracionMs;
    }

    public int getId() {
        return id;
    }

    public int getNumeroFotos() {
        return numeroFotos;
    }

    public int getPrecioPorFotoCentimos() {
        return precioPorFotoCentimos;
    }

    public long getDuracionMs() {
        return duracionMs;
    }

    public int calcularImporteCentimos() {
        return numeroFotos * precioPorFotoCentimos;
    }

    @Override
    public String toString() {
        return "Encargo " + id + " [" + numeroFotos + " fotos, "
                + precioPorFotoCentimos + " cént./foto, " + duracionMs + " ms]";
    }
}
