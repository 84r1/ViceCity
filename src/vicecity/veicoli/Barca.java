package vicecity.veicoli;

public class Barca extends Veicolo {
    private double lunghezza;

    public Barca(String nome, int velocitaMassima, int danni, double lunghezza) {
        super(nome, velocitaMassima, danni);
        this.lunghezza = lunghezza;
    }

    public double getLunghezza() {
        return lunghezza;
    }

    @Override
    public int costoPerPunto() {
        return 30;
    }

    @Override
    public int costoExtra() {
        return 200;
    }

    @Override
    public String datiSpecifici() {
        return "lunghezza: " + lunghezza + " m";
    }
}