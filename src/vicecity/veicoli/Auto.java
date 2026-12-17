package vicecity.veicoli;

public class Auto extends VeicoloStradale {
    private int numeroPorte;
    private boolean turbo;

    public Auto(String nome, int velocitaMassima, int danni, int numeroPorte, boolean turbo, int valoreMercato) {
        super(nome, velocitaMassima, danni, valoreMercato);
        this.numeroPorte = numeroPorte;
        this.turbo = turbo;
    }

    public int getNumeroPorte() {
        return numeroPorte;
    }

    public boolean haTurbo() {
        return turbo;
    }

    @Override
    public int velocitaEffettiva() {
        if (turbo) {
            return getVelocitaMassima() + 20;
        }

        return getVelocitaMassima();
    }

    @Override
    public int costoPerPunto() {
        return 20;
    }

    @Override
    public int costoExtra() {
        if (turbo) {
            return 500;
        }

        return 0;
    }

    @Override
    public String datiSpecifici() {
        return "porte: " + numeroPorte + ", turbo: " + turbo;
    }
}