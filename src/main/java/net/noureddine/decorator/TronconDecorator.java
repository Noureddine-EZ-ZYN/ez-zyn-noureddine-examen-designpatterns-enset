package net.noureddine.decorator;


import net.noureddine.model.Site;

public abstract class TronconDecorator implements TronconTarifiable {

    protected TronconTarifiable troncon;

    public TronconDecorator(TronconTarifiable troncon) {
        this.troncon = troncon;
    }

    @Override
    public Site getDepart() {
        return troncon.getDepart();
    }

    @Override
    public Site getArrivee() {
        return troncon.getArrivee();
    }

    @Override
    public double getDistance() {
        return troncon.getDistance();
    }

    @Override
    public double calculerCout(double poids) {
        return troncon.calculerCout(poids);
    }
}