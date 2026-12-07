package net.noureddine;

import net.noureddine.model.*;
import net.noureddine.strategy.*;
import net.noureddine.decorator.*;
import net.noureddine.observer.*;
import net.noureddine.aspect.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("   SYSTEME DE GESTION DES EXPEDITIONS");
        System.out.println("======================================");

        // 1. Création des sites
        Site casa = new Site("S1", "Casablanca", "DEPOT");
        Site rabat = new Site("S2", "Rabat", "CENTRE_TRI");
        Site fes = new Site("S3", "Fès", "RELAIS");

        // 2. Création du colis
        Colis colis = new Colis("C001", 10);

        // 3. Création des tronçons avec Strategy
        Troncon t1 = new Troncon(
                casa, rabat, 100, new TarifStandard()
        );

        Troncon t2 = new Troncon(
                rabat, fes, 200, new TarifExpress()
        );

        // 4. Ajout des options avec Decorator
        TronconTarifiable troncon1 =
                new SuiviRenforce(t1);

        TronconTarifiable troncon2 =
                new ManutentionSpeciale(
                        new SuiviRenforce(t2)
                );

        // 5. Création de l'expédition
        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(troncon1);
        expedition.ajouterTroncon(troncon2);

        // 6. Abonnement des observateurs
        Observateur client =
                new ClientObservateur("Client");

        Observateur service =
                new ClientObservateur("Service de suivi");

        expedition.ajouterObservateur(client);
        expedition.ajouterObservateur(service);

        // 7. Affichage des informations
        System.out.println("\n===== INFORMATIONS =====");

        System.out.println("Reference : "
                + colis.getReference());

        System.out.println("Poids : "
                + colis.getPoids() + " kg");

        System.out.println("Etat initial : "
                + expedition.getEtat());

        // 8. Calcul du coût
        System.out.println("\n===== CALCUL DU COUT =====");

        System.out.println("Cout total : "
                + expedition.estimerCout() + " DH");

        // 9. Test sécurité avec CLIENT
        System.out.println("\n===== TEST CLIENT =====");

        SecurityContext.setRole("CLIENT");

        try {
            expedition.expedier();
        } catch (SecurityException e) {
            System.out.println("Acces refuse : "
                    + e.getMessage());
        }

        System.out.println("Etat : "
                + expedition.getEtat());

        // 10. Test sécurité avec AGENT
        System.out.println("\n===== TEST AGENT =====");

        SecurityContext.setRole("AGENT");

        expedition.expedier();

        System.out.println("Etat : "
                + expedition.getEtat());

        expedition.confirmerLivraison();

        System.out.println("Etat final : "
                + expedition.getEtat());

        // 11. Désabonnement du client
        expedition.supprimerObservateur(client);

        SecurityContext.clear();

        System.out.println("\n======================================");
        System.out.println("          FIN DU TEST GLOBAL");
        System.out.println("======================================");
    }
}