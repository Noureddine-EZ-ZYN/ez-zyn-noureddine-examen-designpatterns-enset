package net.noureddine.strategy;

public class TarifStandard implements PolitiqueTarifaire {

    @Override
    public double calculer(double poids, double distance) {
        return 5 + 0.08 * distance + 1.50 * poids;
    }
}