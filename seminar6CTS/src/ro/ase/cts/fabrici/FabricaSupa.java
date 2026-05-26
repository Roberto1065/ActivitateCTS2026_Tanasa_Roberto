package ro.ase.cts.fabrici;

import ro.ase.cts.clase.FelDeMancare;
import ro.ase.cts.clase.SupaDeLegume;
import ro.ase.cts.clase.SupaDeVita;
import ro.ase.cts.enums.TipFelDeMancare;
import ro.ase.cts.enums.TipSupa;

public class FabricaSupa implements FabricaFelDeMancare{
    @Override
    public FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret) {
        return switch(tip){
            case TipSupa.SupaDeVita -> new SupaDeVita(gramaj,pret);
            case TipSupa.SupaDeLegume ->  new SupaDeLegume(gramaj,pret);
            default -> null;
        };
    }

    @Override
    public FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret, int calorii) {
        return null;
    }
}
