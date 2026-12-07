package net.noureddine;

import net.noureddine.model.*;
import net.noureddine.strategy.*;
import net.noureddine.observer.*;

public class Main {

    public static void main(String[] args) {

        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");

        Colis colis = new Colis("C001", 10);

        Troncon troncon = new Troncon(
                casa, rabat, 100, new TarifStandard()
        );

        Expedition expedition = new Expedition(colis);

        // Création des observateurs
        Observateur client = new ClientObservateur("Noureddine");
        Observateur service = new ClientObservateur("Service de suivi");

        // Abonnement
        expedition.ajouterObservateur(client);
        expedition.ajouterObservateur(service);

        // Ajout du tronçon
        expedition.ajouterTroncon(troncon);

        // Changement d'état
        expedition.expedier();

        expedition.confirmerLivraison();

        // Désabonnement
        expedition.supprimerObservateur(client);
    }
}