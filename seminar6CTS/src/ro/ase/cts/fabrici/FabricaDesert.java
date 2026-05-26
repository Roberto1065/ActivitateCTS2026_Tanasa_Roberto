package ro.ase.cts.fabrici;

import ro.ase.cts.clase.Clatite;
import ro.ase.cts.clase.FelDeMancare;
import ro.ase.cts.clase.Papanasi;
import ro.ase.cts.enums.TipDesert;
import ro.ase.cts.enums.TipFelDeMancare;

public class FabricaDesert implements FabricaFelDeMancare {
    @Override
    public FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret) {
        return null;
    }

    @Override
    public FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret, int calorii) {
        return switch(tip){
          case TipDesert.Papanasi -> new Papanasi(calorii,gramaj,pret);
          case TipDesert.Clatite ->  new Clatite(calorii,gramaj,pret);
          default -> null;
        };
    }
}
