package veicoli;

public abstract class Veicolo implements Comparable<Veicolo> {
    private String nome;
    private int velocitaMax;
    private int danni;

    public Veicolo(String nome, int velocitaMax, int danni) {
        this.nome = nome;
        this.velocitaMax = velocitaMax;
        this.danni = Math.max(0, Math.min(100, danni));
    }

    public String getNome() {
        return nome;
    }

    public int getVelocitaMax() {
        return velocitaMax;
    }

    public int getDanni() {
        return danni;
    }

    public void subisciDanno(int punti) {
        if (punti > 0) {
            danni = Math.min(100, danni + punti);
        }
    }

    public int velocitaEffettiva() {
        return velocitaMax;
    }

    public int costoRiparazione() {
        return danni * costoPerPunto() + costoExtra();
    }

    protected abstract int costoPerPunto();
    protected abstract int costoExtra();

    @Override
    public int compareTo(Veicolo altro) {
        return Integer.compare(this.velocitaEffettiva(), altro.velocitaEffettiva());
    }

    @Override
    public String toString() {
        return nome + " | Vel: " + velocitaEffettiva() + " km/h | Danni: " + danni +
                " | Riparazione: " + costoRiparazione() + " $";
    }
}
