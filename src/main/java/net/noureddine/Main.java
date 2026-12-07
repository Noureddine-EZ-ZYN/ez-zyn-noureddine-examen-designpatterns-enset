package net.noureddine;

import net.noureddine.adapter.AdaptateurTarif;
import net.noureddine.adapter.AncienCalculateur;
import net.noureddine.model.Site;
import net.noureddine.model.Troncon;
import net.noureddine.strategy.TarifExpress;
import net.noureddine.strategy.TarifStandard;

public class Main {

    public static void main(String[] args) {

        // Création des sites
        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");

        // Création d'un tronçon avec tarif standard
        Troncon troncon = new Troncon(
                casa,
                rabat,
                100,
                new TarifStandard()
        );

        // Test Strategy : tarif standard
        System.out.println("===== TEST STRATEGY =====");

        System.out.println("Tarif standard : "
                + troncon.calculerCout(10) + " DH");

        // Changement dynamique de stratégie
        troncon.setPolitique(new TarifExpress());

        System.out.println("Tarif express : "
                + troncon.calculerCout(10) + " DH");


        // Test Adapter
        System.out.println("\n===== TEST ADAPTER =====");

        AncienCalculateur ancien = new AncienCalculateur();

        AdaptateurTarif adaptateur = new AdaptateurTarif(ancien);

        troncon.setPolitique(adaptateur);

        System.out.println("Tarif ancien calculateur : "
                + troncon.calculerCout(10) + " DH");
    }
}