package net.noureddine.model;


public class Colis {

    private String reference;
    private double poids;

    public Colis(String reference, double poids) {
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("Référence obligatoire");
        }

        if (poids <= 0) {
            throw new IllegalArgumentException("Le poids doit être positif");
        }

        this.reference = reference;
        this.poids = poids;
    }

    public String getReference() {
        return reference;
    }

    public double getPoids() {
        return poids;
    }

    @Override
    public String toString() {
        return "Colis{" +
                "reference='" + reference + '\'' +
                ", poids=" + poids + " kg" +
                '}';
    }
}
