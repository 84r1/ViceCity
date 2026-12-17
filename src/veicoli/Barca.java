package veicoli;

public class Barca extends Veicolo {
    private static final int COSTO_PUNTO = 30;
    private static final int COSTO_ALAGGIO = 200;

    private double lunghezza;

    public Barca(String nome, int velocitaMax, int danni, double lunghezza) {
        super(nome, velocitaMax, danni);
        this.lunghezza = lunghezza;
    }

    public double getLunghezza() {
        return lunghezza;
    }

    @Override
    protected int costoPerPunto() {
        return COSTO_PUNTO;
    }

    @Override
    protected int costoExtra() {
        return COSTO_ALAGGIO;
    }

    @Override
    public String toString() {
        return super.toString() + " | Lunghezza: " + lunghezza + " m";
    }
}
