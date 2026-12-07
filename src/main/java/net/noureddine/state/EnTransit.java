package net.noureddine.state;


import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.model.Expedition;

public class EnTransit implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition expedition, TronconTarifiable troncon) {
        throw new IllegalStateException("Modification interdite : expedition en transit !");
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException("Expedition deja expediee !");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        expedition.changerEtat(new Livree());
    }

    @Override
    public String getNom() {
        return "EN TRANSIT";
    }
}