package ro.ase.cts.fabrici;

import ro.ase.cts.clase.FelDeMancare;
import ro.ase.cts.enums.TipFelDeMancare;

public interface FabricaFelDeMancare {
    FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret);
    FelDeMancare creareaFelDeMancare(TipFelDeMancare tip, int gramaj, double pret, int calorii);
}
