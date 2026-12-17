package veicoli;

public class Carrello extends Veicolo {
    private static final int COSTO_PUNTO = 20;

    public Carrello(String nome, int velocitaMax, int danni) {
        super(nome, velocitaMax, danni);
    }

    @Override
    protected int costoPerPunto() {
        return COSTO_PUNTO;
    }

    @Override
    protected int costoExtra() {
        return 0;
    }
}
