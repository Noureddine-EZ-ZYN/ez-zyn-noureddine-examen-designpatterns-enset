package net.noureddine.adapter;

public class AncienCalculateur {

    public int prixCentimes(int poidsGrammes, double distanceKm) {

        double poidsKg = poidsGrammes / 1000.0;

        double prix = 5 + 0.08 * distanceKm + 1.50 * poidsKg;

        return (int) Math.round(prix * 100);
    }
}