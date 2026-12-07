package net.noureddine.state;

import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.model.Expedition;

public interface EtatExpedition {

    void ajouterTroncon(Expedition expedition, TronconTarifiable troncon);

    void expedier(Expedition expedition);

    void confirmerLivraison(Expedition expedition);

    String getNom();
}