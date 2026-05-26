package ro.ase.cts.clase;

public class Clatite extends Desert{
    int calorii;
    int gramaj;
    double pret;

    public Clatite(int calorii, int gramaj, double pret) {
        this.calorii = calorii;
        this.gramaj = gramaj;
        this.pret = pret;
    }

    @Override
    public void afisareDescriere() {
        System.out.println("Clatite");
    }
}
