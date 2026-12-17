package veicoli;

public class Moto extends VeicoloStradale {
    private static final int COSTO_PUNTO = 10;

    private int cilindrata;

    public Moto(String nome, int velocitaMax, int danni, int cilindrata, int valoreMercato) {
        super(nome, velocitaMax, danni, valoreMercato);
        this.cilindrata = cilindrata;
    }

    public int getCilindrata() {
        return cilindrata;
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
        return super.toString() + " | Cilindrata: " + cilindrata + " cc";
    }
}
