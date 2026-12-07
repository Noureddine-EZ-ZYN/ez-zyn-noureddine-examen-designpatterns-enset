package net.noureddine;

import net.noureddine.adapter.AdaptateurTarif;
import net.noureddine.adapter.AncienCalculateur;
import net.noureddine.decorator.ManutentionSpeciale;
import net.noureddine.decorator.SuiviRenforce;
import net.noureddine.decorator.TronconTarifiable;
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

        System.out.println("===== SANS OPTION =====");
        System.out.println(troncon.calculerCout(10) + " DH");

        System.out.println("\n===== AVEC SUIVI RENFORCE =====");
        TronconTarifiable suivi = new SuiviRenforce(troncon);
        System.out.println(suivi.calculerCout(10) + " DH");

        System.out.println("\n===== AVEC LES DEUX OPTIONS =====");
        TronconTarifiable deuxOptions =
                new ManutentionSpeciale(
                        new SuiviRenforce(troncon)
                );

        System.out.println(deuxOptions.calculerCout(10) + " DH");
    }
}