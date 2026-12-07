package net.noureddine.decorator;

public class SuiviRenforce extends TronconDecorator {

    public SuiviRenforce(TronconTarifiable troncon) {
        super(troncon);
    }

    @Override
    public double calculerCout(double poids) {
        return super.calculerCout(poids) + 3;
    }
}