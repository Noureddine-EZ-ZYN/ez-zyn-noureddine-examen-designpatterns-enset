package net.noureddine;
import net.noureddine.decorator.ManutentionSpeciale;
import net.noureddine.decorator.SuiviRenforce;
import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.model.Colis;
import net.noureddine.model.Expedition;
import net.noureddine.model.Site;
import net.noureddine.model.Troncon;
import net.noureddine.strategy.TarifExpress;
import net.noureddine.strategy.TarifStandard;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");
        Site fes = new Site("S3", "Fès", "RELAIS");

        Colis colis = new Colis("C001", 10);

        Troncon t1 = new Troncon(casa, rabat, 100, new TarifStandard());
        Troncon t2 = new Troncon(rabat, fes, 200, new TarifExpress());

        TronconTarifiable option1 = new SuiviRenforce(t1);
        TronconTarifiable option2 = new ManutentionSpeciale(t2);

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(option1);
        expedition.ajouterTroncon(option2);

        System.out.println("Etat : " + expedition.getEtat());
        System.out.println("Cout : " + expedition.estimerCout() + " DH");

        expedition.expedier();
        System.out.println("Etat : " + expedition.getEtat());

        expedition.confirmerLivraison();
        System.out.println("Etat : " + expedition.getEtat());
    }
}