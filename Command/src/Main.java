import clase.Autobuz;
import clase.Command;
import clase.Operator;
import clase.Plecare;

public class Main{
    static void main(String[] args) {
        Operator opeartor=new Operator();
        Command comanda1=new Plecare(new Autobuz("Mercedes"),223);
        Command comanda2=new Plecare(new Autobuz("Audi"),100);



        opeartor.adaugaComanda(comanda1);
        opeartor.adaugaComanda(comanda2);
        opeartor.adaugaComanda(new Plecare(new Autobuz("Volvo"),101));

        opeartor.executaComanda();
        opeartor.executaComanda();
        opeartor.executaComanda();
        opeartor.executaComanda();

    }
}
/*
In cadrul unei autobaze este ceruta implementarea unui modul software prin care operatorul
sa poata solicita plecarile pentru fiecare autobuz de la capat de linie si pe ce linie va merge
(numarul liniei). Comenzile de plecare pe o anumita linie vor fi salvate intr-o colectie, iar in
momentul in care autobuzul este disponibil acesta va prelua comanda de plecare in traseu.
Operatorul are posibilitatea sa stabileasca plecarile de la prima ora a zilei, astfel nu mai este
necesara interventia acestuia pe timpul zilei
 */