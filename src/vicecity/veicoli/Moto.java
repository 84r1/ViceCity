package vicecity.veicoli;

public class Moto extends VeicoloStradale {
    private int cilindrata;

    public Moto(String nome, int velocitaMassima, int danni, int cilindrata, int valoreMercato) {
        super(nome, velocitaMassima, danni, valoreMercato);
        this.cilindrata = cilindrata;
    }

    public int getCilindrata() {
        return cilindrata;
    }

    @Override
    public int costoPerPunto() {
        return 10;
    }

    @Override
    public String datiSpecifici() {
        return "cilindrata: " + cilindrata + " cc";
    }
}