package vicecity.veicoli;

public abstract class Veicolo {
    private String nome;
    private int velocitaMassima;
    private int danni;

    public Veicolo(String nome, int velocitaMassima, int danni) {
        this.nome = nome;
        this.velocitaMassima = velocitaMassima;
        this.danni = danni;
    }

    public String getNome() {
        return nome;
    }

    public int getVelocitaMassima() {
        return velocitaMassima;
    }

    public int getDanni() {
        return danni;
    }

    public void subisciDanno(int punti) {
        if (punti < 0) {
            System.out.println("Danno negativo rifiutato.");
        } else {
            danni = danni + punti;

            if (danni > 100) {
                danni = 100;
            }
        }
    }

    public int velocitaEffettiva() {
        return velocitaMassima;
    }

    public abstract int costoPerPunto();

    public int costoExtra() {
        return 0;
    }

    public int costoRiparazione() {
        return danni * costoPerPunto() + costoExtra();
    }

    public abstract String datiSpecifici();

    @Override
    public String toString() {
        return getNome() + " | velocità: " + velocitaEffettiva() + " km/h" + " | danni: " + getDanni() + " | riparazione: " + costoRiparazione() + " $" + " | " + datiSpecifici();
    }
}