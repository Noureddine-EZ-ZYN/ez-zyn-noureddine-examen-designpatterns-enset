package net.noureddine.state;
import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.model.Expedition;

public class Livree implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition expedition, TronconTarifiable troncon) {
        throw new IllegalStateException("Expedition livree : modification interdite !");
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException("Expedition deja livree !");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException("Expedition deja livree !");
    }

    @Override
    public String getNom() {
        return "LIVREE";
    }
}