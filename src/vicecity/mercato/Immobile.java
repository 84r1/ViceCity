package vicecity.mercato;

public class Immobile implements Vendibile {
    private String nome;
    private double metriQuadri;
    private int prezzoAlMetroQuadro;

    public Immobile(String nome, double metriQuadri, int prezzoAlMetroQuadro) {
        this.nome = nome;
        this.metriQuadri = metriQuadri;
        this.prezzoAlMetroQuadro = prezzoAlMetroQuadro;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public double getMetriQuadri() {
        return metriQuadri;
    }

    public int getPrezzoAlMetroQuadro() {
        return prezzoAlMetroQuadro;
    }

    @Override
    public int prezzoVendita() {
        return (int) (metriQuadri * prezzoAlMetroQuadro);
    }
}