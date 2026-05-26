package ro.ase.cts.program;

import ro.ase.cts.clase.FelDeMancare;
import ro.ase.cts.enums.TipDesert;
import ro.ase.cts.enums.TipSupa;
import ro.ase.cts.fabrici.FabricaFelDeMancare;
import ro.ase.cts.fabrici.FabricaSupa;

public class Main {
    public static void main(String[] args) {
        FabricaFelDeMancare fabricaFelDeMancare=new FabricaSupa();
        FelDeMancare supaDeVita=fabricaFelDeMancare.creareaFelDeMancare(TipSupa.SupaDeVita,200,100);
        FelDeMancare supaDeLegume=fabricaFelDeMancare.creareaFelDeMancare(TipSupa.SupaDeLegume,400,150);

        FelDeMancare clatite=fabricaFelDeMancare.creareaFelDeMancare(TipDesert.Clatite,250,100,1000);
        FelDeMancare papanasi=fabricaFelDeMancare.creareaFelDeMancare(TipDesert.Papanasi,200,150);
    }

    /*
        springboot, facultate(cts), aplicatie
        sala, tuns
        controlor?

     */

    // 15:50 -> 16:50 1h _/ + 30 min -> 17:20// 0 min -> 5 _/ + 19min -> 5:20pm end
}
