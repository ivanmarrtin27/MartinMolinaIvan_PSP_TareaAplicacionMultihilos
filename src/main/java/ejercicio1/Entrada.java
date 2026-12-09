package ejercicio1;

public class Entrada {

    private int numero;
    private String comprador;
    private String taquilla;

    public Entrada(int numero, String comprador, String taquilla) {
        setNumero(numero);
        setComprador(comprador);
        setTaquilla(taquilla);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("ERROR: El número de entrada debe ser positivo.");
        }
        this.numero = numero;
    }

    public String getComprador() {
        return comprador;
    }

    public void setComprador(String comprador) {
        if (comprador == null || comprador.isBlank()) {
            throw new IllegalArgumentException("ERROR: El comprador no puede estar vacío.");
        }
        this.comprador = comprador.trim();
    }

    public String getTaquilla() {
        return taquilla;
    }

    public void setTaquilla(String taquilla) {
        if (taquilla == null || taquilla.isBlank()) {
            throw new IllegalArgumentException("ERROR: La taquilla no puede estar vacía.");
        }
        this.taquilla = taquilla.trim();
    }

    @Override
    public String toString() {
        return "Entrada nº " + numero + " | Comprador: " + comprador + " | Taquilla: " + taquilla;
    }
}
