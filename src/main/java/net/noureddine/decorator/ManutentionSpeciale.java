package net.noureddine.decorator;

public class ManutentionSpeciale extends TronconDecorator {

    public ManutentionSpeciale(TronconTarifiable troncon) {
        super(troncon);
    }

    @Override
    public double calculerCout(double poids) {
        return super.calculerCout(poids) + 7;
    }
}