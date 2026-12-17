package vicecity.app;

import vicecity.garage.Garage;
import vicecity.mercato.Immobile;
import vicecity.mercato.Portafoglio;
import vicecity.veicoli.Auto;
import vicecity.veicoli.Barca;
import vicecity.veicoli.Carrello;
import vicecity.veicoli.Elicottero;
import vicecity.veicoli.Moto;
import vicecity.veicoli.Veicolo;

public class Main {
    public static void main(String[] args) {
        Auto cometa = new Auto("Cometa GT", 280, 40, 2, true, 95000);

        Auto berlina = new Auto("Berlina Leonida", 180, 0, 4, false, 22000);

        Moto furia = new Moto("Furia 900", 290, 50, 900, 18000);

        Barca squalo = new Barca("Squalo 32", 90, 20, 9.5);

        Carrello carrello = new Carrello("Carrello da golf", 30, 10);

        Moto ruggine = new Moto("Ruggine 125", 110, 100, 125, 800);

        Elicottero elicottero = new Elicottero("Falco", 240, 10, 4);

        System.out.println("=== Veicoli ===");
        System.out.println(cometa);
        System.out.println(berlina);
        System.out.println(furia);
        System.out.println(squalo);
        System.out.println(carrello);
        System.out.println(ruggine);
        System.out.println(elicottero);

        System.out.println();
        System.out.println("=== Garage ===");

        Garage garage = new Garage();
        garage.aggiungi(cometa);
        garage.aggiungi(berlina);
        garage.aggiungi(furia);
        garage.aggiungi(squalo);
        garage.aggiungi(carrello);
        garage.aggiungi(ruggine);
        garage.aggiungi(elicottero);

        garage.stampa();
        System.out.println("Costo totale riparazioni: " + garage.costoTotaleRiparazioni() + " $");
        System.out.println("Numero di auto: " + garage.contaAuto());
        Veicolo piuVeloce = garage.veicoloPiuVeloce();

        if (piuVeloce != null) {
            System.out.println("Veicolo più veloce: " + piuVeloce.getNome() + " (" + piuVeloce.velocitaEffettiva() + " km/h)");
        }

        System.out.println();
        System.out.println("=== Portafoglio ===");

        Portafoglio portafoglio = new Portafoglio();
        portafoglio.aggiungi(cometa);
        portafoglio.aggiungi(berlina);
        portafoglio.aggiungi(furia);
        portafoglio.aggiungi(ruggine);
        portafoglio.aggiungi(new Immobile("Attico sul lungomare", 120, 4500));

        portafoglio.stampa();
        System.out.println("Patrimonio totale: " + portafoglio.patrimonio() + " $");

        System.out.println();
        System.out.println("=== Danno ===");

        squalo.subisciDanno(90);
        System.out.println(squalo);

        berlina.subisciDanno(-10);
        System.out.println(berlina);

        berlina.subisciDanno(15);
        System.out.println(berlina);

        System.out.println();
        System.out.println("=== Garage pieno ===");

        Garage garagePieno = new Garage();

        for (int i = 0; i < 10; i++) {
            garagePieno.aggiungi(cometa);
        }

        System.out.println("Aggiunta dell'undicesimo veicolo: " + garagePieno.aggiungi(furia));
    }
}