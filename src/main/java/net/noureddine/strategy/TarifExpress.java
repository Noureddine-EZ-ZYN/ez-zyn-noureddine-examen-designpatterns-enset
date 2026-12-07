package net.noureddine.strategy;

public class TarifExpress implements PolitiqueTarifaire {

    @Override
    public double calculer(double poids, double distance) {
        return 10 + 0.12 * distance + 2 * poids;
    }
}
