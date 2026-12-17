package veicoli;

public class Elicottero extends Veicolo {
    private static final int COSTO_PUNTO = 50;

    private int paleRotore;

    public Elicottero(String nome, int velocitaMax, int danni, int paleRotore) {
        super(nome, velocitaMax, danni);
        this.paleRotore = paleRotore;
    }

    public int getPaleRotore() {
        return paleRotore;
    }

    @Override
    protected int costoPerPunto() {
        return COSTO_PUNTO;
    }

    @Override
    protected int costoExtra() {
        return 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Pale rotore: " + paleRotore;
    }
}
