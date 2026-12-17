package vicecity.garage;
import vicecity.veicoli.Auto;
import vicecity.veicoli.Veicolo;

public class Garage {
    private Veicolo[] veicoli;
    private int numeroVeicoli;

    public Garage() {
        veicoli = new Veicolo[10];
        numeroVeicoli = 0;
    }

    public boolean aggiungi(Veicolo veicolo) {
        if (numeroVeicoli == veicoli.length) {
            return false;
        }

        veicoli[numeroVeicoli] = veicolo;
        numeroVeicoli++;
        return true;
    }

    public void stampa() {
        for (int i = 0; i < numeroVeicoli; i++) {
            System.out.println(veicoli[i]);
        }
    }

    public int costoTotaleRiparazioni() {
        int totale = 0;

        for (int i = 0; i < numeroVeicoli; i++) {
            totale = totale + veicoli[i].costoRiparazione();
        }

        return totale;
    }

    public Veicolo veicoloPiuVeloce() {
        if (numeroVeicoli == 0) {
            return null;
        }

        Veicolo piuVeloce = veicoli[0];

        for (int i = 1; i < numeroVeicoli; i++) {
            if (veicoli[i].velocitaEffettiva()
                    > piuVeloce.velocitaEffettiva()) {
                piuVeloce = veicoli[i];
            }
        }

        return piuVeloce;
    }

    public int contaAuto() {
        int conteggio = 0;

        for (int i = 0; i < numeroVeicoli; i++) {
            if (veicoli[i] instanceof Auto) {
                conteggio++;
            }
        }

        return conteggio;
    }

    public int getNumeroVeicoli() {
        return numeroVeicoli;
    }
}