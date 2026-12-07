package net.noureddine.observer;

public class ClientObservateur implements Observateur {

    private String nom;

    public ClientObservateur(String nom) {
        this.nom = nom;
    }

    @Override
    public void notifier(String message) {
        System.out.println("Notification pour " + nom + " : " + message);
    }
}