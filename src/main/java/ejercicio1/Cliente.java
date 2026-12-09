package ejercicio1;

public class Cliente {

    private String nombre;
    private int numeroEntradas;

    public Cliente(String nombre, int numeroEntradas) {
        setNombre(nombre);
        setNumeroEntradas(numeroEntradas);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.equals("")) {
            throw new IllegalArgumentException("ERROR: Hay que poner un nombre.");
        }
        this.nombre = nombre;
    }

    public int getNumeroEntradas() {
        return numeroEntradas;
    }

    public void setNumeroEntradas(int numeroEntradas) {
        if (numeroEntradas <= 0) {
            throw new IllegalArgumentException("ERROR: El número de entradas debe ser positivo.");
        }
        this.numeroEntradas = numeroEntradas;
    }

    @Override
    public String toString() {
        return nombre + " (" + numeroEntradas + " entradas)";
    }
}
