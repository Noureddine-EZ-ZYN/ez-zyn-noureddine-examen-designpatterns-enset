package net.noureddine.decorator;

import net.noureddine.model.Site;

public interface TronconTarifiable {
    Site getDepart();
    Site getArrivee();
    double getDistance();
    double calculerCout(double poids);
}