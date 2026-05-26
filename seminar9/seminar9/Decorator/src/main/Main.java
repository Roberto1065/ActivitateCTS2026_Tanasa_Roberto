package main;

import clase.NotaDePlata;
import clase.NotaDePlataAbstracta;
import decorator.NotaDePlata1Mai;
import decorator.NotaDePlataAnulNou;
import decorator.NotaDePlataDecorator;

public class Main {
    static void main(String[] args) {
        NotaDePlataAbstracta notaDePlata = new NotaDePlata(200, "31 decembrie 2029");
        notaDePlata.printeaza();
        NotaDePlataDecorator notaDePlataDecorator;

        int a = 2;
        if (a == 1) {
            notaDePlataDecorator = new NotaDePlataAnulNou(notaDePlata);
        }
        else {
         notaDePlataDecorator = new NotaDePlata1Mai(notaDePlata);
        }
        notaDePlataDecorator.printeaza();
        notaDePlataDecorator.printezaFelicitare();

    }

}
/*
Cu ocazia sărbătorilor de sfârșit de an managerul restaurantului dorește ca atunci când este
printat o notă să se printeze și o felicitare de la Mulți ani pentru client. Se dorește adăugarea acestei
noi funcționalități pentru clasa NotaDePlata la printare.
 */