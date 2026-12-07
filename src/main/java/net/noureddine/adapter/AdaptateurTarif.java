package net.noureddine.adapter;


import net.noureddine.strategy.PolitiqueTarifaire;

public class AdaptateurTarif implements PolitiqueTarifaire {

    private AncienCalculateur ancienCalculateur;

    public AdaptateurTarif(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculer(double poids, double distance) {

        // Conversion kg vers grammes
        int poidsGrammes = (int) Math.round(poids * 1000);

        // Appel de l'ancien calculateur
        int prixCentimes =
                ancienCalculateur.prixCentimes(poidsGrammes, distance);

        // Conversion centimes vers DH
        return prixCentimes / 100.0;
    }
}
