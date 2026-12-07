package net.noureddine;

import net.noureddine.model.*;
import net.noureddine.strategy.*;
import net.noureddine.aspect.*;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");

        Colis colis = new Colis("C001", 10);

        Troncon troncon = new Troncon(
                casa, rabat, 100, new TarifStandard()
        );

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(troncon);

        // Test avec un CLIENT
        SecurityContext.setRole("CLIENT");

        System.out.println("===== TEST CLIENT =====");

        try {
            expedition.expedier();
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Etat : " + expedition.getEtat());

        // Test avec un AGENT
        SecurityContext.setRole("AGENT");

        System.out.println("\n===== TEST AGENT =====");

        expedition.expedier();

        System.out.println("Etat : " + expedition.getEtat());

        expedition.confirmerLivraison();

        System.out.println("Etat : " + expedition.getEtat());

        SecurityContext.clear();
    }
}