package veicoli;

import mercato.Vendibile;

public abstract class VeicoloStradale extends Veicolo implements Vendibile {
    private int valoreMercato;

    public VeicoloStradale(String nome, int velocitaMax, int danni, int valoreMercato) {
        super(nome, velocitaMax, danni);
        this.valoreMercato = valoreMercato;
    }

    public int getValoreMercato() {
        return valoreMercato;
    }

    @Override
    public int prezzoVendita() {
        return Math.max(0, valoreMercato - costoRiparazione());
    }
}
