package vicecity.mercato;

public class Portafoglio {
    private Vendibile[] beni;
    private int numeroBeni;

    public Portafoglio() {
        beni = new Vendibile[20];
        numeroBeni = 0;
    }

    public boolean aggiungi(Vendibile bene) {
        if (numeroBeni == beni.length) {
            return false;
        }

        beni[numeroBeni] = bene;
        numeroBeni++;
        return true;
    }

    public void stampa() {
        for (int i = 0; i < numeroBeni; i++) {
            System.out.println(
                    beni[i].getNome()
                            + " | prezzo di vendita: "
                            + beni[i].prezzoVendita() + " $"
            );
        }
    }

    public int patrimonio() {
        int totale = 0;

        for (int i = 0; i < numeroBeni; i++) {
            totale = totale + beni[i].prezzoVendita();
        }

        return totale;
    }
}