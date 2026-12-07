package net.noureddine.model;
import net.noureddine.observer.Observateur;
import net.noureddine.observer.Sujet;
import java.util.ArrayList;
import java.util.List;


import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.state.EtatExpedition;
import net.noureddine.state.Preparation;

public class Expedition implements Sujet {

    private Colis colis;

    private List<TronconTarifiable> itineraire = new ArrayList<>();
    private List<Observateur> observateurs = new ArrayList<>();
    private EtatExpedition etat = new Preparation();

    public Expedition(Colis colis) {
        this.colis = colis;
    }

    public void ajouterTroncon(TronconTarifiable troncon) {
        etat.ajouterTroncon(this, troncon);
    }

    public void ajouterTronconInterne(TronconTarifiable troncon) {
        itineraire.add(troncon);
    }

    public boolean itineraireValide() {

        if (itineraire.isEmpty()) {
            return false;
        }

        for (int i = 0; i < itineraire.size() - 1; i++) {

            if (!itineraire.get(i).getArrivee()
                    .equals(itineraire.get(i + 1).getDepart())) {
                return false;
            }
        }

        return true;
    }

    public void expedier() {
        etat.expedier(this);
    }

    public void confirmerLivraison() {
        etat.confirmerLivraison(this);
    }

    public void changerEtat(EtatExpedition nouvelEtat) {

        String ancienEtat = etat.getNom();

        this.etat = nouvelEtat;

        String nouveauEtat = etat.getNom();

        notifierObservateurs(
                "Expedition " + colis.getReference()
                        + " : " + ancienEtat + " -> " + nouveauEtat
        );
    }

    public double estimerCout() {

        double total = 0;

        for (TronconTarifiable troncon : itineraire) {
            total += troncon.calculerCout(colis.getPoids());
        }

        return total;
    }

    public String getEtat() {
        return etat.getNom();
    }

    public List<TronconTarifiable> getItineraire() {
        return new ArrayList<>(itineraire);
    }

    public Colis getColis() {
        return colis;
    }
    @Override
    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);
    }

    @Override
    public void supprimerObservateur(Observateur observateur) {
        observateurs.remove(observateur);
    }

    @Override
    public void notifierObservateurs(String message) {
        for (Observateur observateur : observateurs) {
            observateur.notifier(message);
        }
    }



}