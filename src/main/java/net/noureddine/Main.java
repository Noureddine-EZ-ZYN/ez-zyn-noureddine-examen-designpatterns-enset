package net.noureddine;
import net.noureddine.model.Site;
import net.noureddine.model.Troncon;
import net.noureddine.strategy.TarifExpress;
import net.noureddine.strategy.TarifStandard;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");

        Troncon troncon = new Troncon(
                casa,
                rabat,
                100,
                new TarifStandard()
        );

        System.out.println("Tarif standard : "
                + troncon.calculerCout(10) + " DH");

        troncon.setPolitique(new TarifExpress());

        System.out.println("Tarif express : "
                + troncon.calculerCout(10) + " DH");
    }
}
