package vicecity.veicoli;

public class Elicottero extends Veicolo {
    private int numeroPale;

    public Elicottero(String nome, int velocitaMassima, int danni, int numeroPale) {
        super(nome, velocitaMassima, danni);
        this.numeroPale = numeroPale;
    }

    public int getNumeroPale() {
        return numeroPale;
    }

    @Override
    public int costoPerPunto() {
        return 50;
    }

    @Override
    public String datiSpecifici() {
        return "pale del rotore: " + numeroPale;
    }
}