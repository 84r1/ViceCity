package vicecity.veicoli;
import vicecity.mercato.Vendibile;

public abstract class VeicoloStradale extends Veicolo implements Vendibile {
    private int valoreMercato;

    public VeicoloStradale(String nome, int velocitaMassima, int danni, int valoreMercato) {
        super(nome, velocitaMassima, danni);
        this.valoreMercato = valoreMercato;
    }

    public int getValoreMercato() {
        return valoreMercato;
    }

    @Override
    public int prezzoVendita() {
        int prezzo = valoreMercato - costoRiparazione();

        if (prezzo < 0) {
            prezzo = 0;
        }

        return prezzo;
    }
}