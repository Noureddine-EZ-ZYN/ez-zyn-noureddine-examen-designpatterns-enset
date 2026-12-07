package net.noureddine;

import net.noureddine.model.*;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("S1", "Casablanca", "DEPOT");

        Colis colis = new Colis("C001", 10);

        System.out.println("===== TEST LOGGING =====");

        colis.getReference();

        colis.getPoids();

        // Appel invalide pour provoquer une exception
        try {
            new Colis("C002", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception interceptée dans Main");
        }
    }
}