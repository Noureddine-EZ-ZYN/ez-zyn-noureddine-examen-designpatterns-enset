package net.noureddine.state;


import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.model.Expedition;

public class Preparation implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition expedition, TronconTarifiable troncon) {
        expedition.ajouterTronconInterne(troncon);
    }

    @Override
    public void expedier(Expedition expedition) {
        if (!expedition.itineraireValide()) {
            throw new IllegalStateException("Itineraire invalide !");
        }

        expedition.changerEtat(new EnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException("Impossible : expedition en preparation !");
    }

    @Override
    public String getNom() {
        return "PREPARATION";
    }
}