package net.noureddine.model;


import net.noureddine.decorator.TronconTarifiable;
import net.noureddine.strategy.PolitiqueTarifaire;

public class Troncon implements TronconTarifiable {

    private Site depart;
    private Site arrivee;
    private double distance;
    private PolitiqueTarifaire politique;

    public Troncon(Site depart, Site arrivee,
                   double distance, PolitiqueTarifaire politique) {

        if (depart == null || arrivee == null)
            throw new IllegalArgumentException("Sites obligatoires");

        if (distance <= 0)
            throw new IllegalArgumentException("Distance invalide");

        if (politique == null)
            throw new IllegalArgumentException("Politique obligatoire");

        this.depart = depart;
        this.arrivee = arrivee;
        this.distance = distance;
        this.politique = politique;
    }

    public double calculerCout(double poids) {
        return politique.calculer(poids, distance);
    }

    public void setPolitique(PolitiqueTarifaire politique) {
        if (politique == null)
            throw new IllegalArgumentException("Politique obligatoire");

        this.politique = politique;
    }

    public Site getDepart() {
        return depart;
    }

    public Site getArrivee() {
        return arrivee;
    }

    public double getDistance() {
        return distance;
    }
}
