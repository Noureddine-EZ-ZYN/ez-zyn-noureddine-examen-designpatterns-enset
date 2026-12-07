package net.noureddine.model;

public class Site {

    private String code;
    private String nom;
    private String type;

    public Site(String code, String nom, String type) {
        this.code = code;
        this.nom = nom;
        this.type = type;
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return nom + " (" + code + ")";
    }
}
