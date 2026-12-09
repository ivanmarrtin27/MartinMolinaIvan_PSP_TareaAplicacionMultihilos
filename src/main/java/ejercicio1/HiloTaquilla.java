package ejercicio1;

public class HiloTaquilla extends Thread {

    private final Taquilla taquilla;

    public HiloTaquilla(Taquilla taquilla) {
        super(taquilla.getNombre());
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        taquilla.atenderCola();
    }
}
