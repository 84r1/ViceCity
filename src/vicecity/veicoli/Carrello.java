package vicecity.veicoli;

public class Carrello extends Veicolo {

    public Carrello(String nome, int velocitaMassima, int danni) {
        super(nome, velocitaMassima, danni);
    }

    @Override
    public int costoPerPunto() {
        return 20;
    }

    @Override
    public String datiSpecifici() {
        return "carrello da golf";
    }
}