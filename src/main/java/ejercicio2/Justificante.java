package ejercicio2;

public class Justificante {

    private final int idEncargo;
    private final int importeTotalCentimos;
    private final String nombreHilo;

    public Justificante(int idEncargo, int importeTotalCentimos, String nombreHilo) {
        if (idEncargo <= 0) {
            throw new IllegalArgumentException("ERROR: Id de encargo incorrecto.");
        }
        if (importeTotalCentimos <= 0) {
            throw new IllegalArgumentException("ERROR: El importe no puede ser cero o negativo.");
        }
        if (nombreHilo == null || nombreHilo.equals("")) {
            throw new IllegalArgumentException("ERROR: Falta el nombre del hilo.");
        }
        this.idEncargo = idEncargo;
        this.importeTotalCentimos = importeTotalCentimos;
        this.nombreHilo = nombreHilo;
    }

    public int getIdEncargo() {
        return idEncargo;
    }

    public int getImporteTotalCentimos() {
        return importeTotalCentimos;
    }

    public String getNombreHilo() {
        return nombreHilo;
    }

    @Override
    public String toString() {
        return "Justificante encargo " + idEncargo
                + " | Importe: " + importeTotalCentimos + " céntimos"
                + " | Hilo: " + nombreHilo;
    }
}
