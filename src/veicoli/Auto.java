package veicoli;

public class Auto extends VeicoloStradale {
    private static final int BONUS_TURBO = 20;
    private static final int EXTRA_RIPARAZIONE_TURBO = 500;
    private static final int COSTO_PUNTO = 20;

    private int numeroPorte;
    private boolean turbo;

    public Auto(String nome, int velocitaMax, int danni, int numeroPorte, boolean turbo, int valoreMercato) {
        super(nome, velocitaMax, danni, valoreMercato);
        this.numeroPorte = numeroPorte;
        this.turbo = turbo;
    }

    public int getNumeroPorte() {
        return numeroPorte;
    }

    public boolean hasTurbo() {
        return turbo;
    }

    @Override
    public int velocitaEffettiva() {
        return super.velocitaEffettiva() + (turbo ? BONUS_TURBO : 0);
    }

    @Override
    protected int costoPerPunto() {
        return COSTO_PUNTO;
    }

    @Override
    protected int costoExtra() {
        return turbo ? EXTRA_RIPARAZIONE_TURBO : 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Porte: " + numeroPorte + " | Turbo: " + (turbo ? "Sì" : "No");
    }
}
