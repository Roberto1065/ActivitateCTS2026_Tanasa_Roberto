package main;

import clase.*;

public class Main{
    static void main(String[] args) {
        CalatorieHandler calatorieAutobuz=new CalatorieAutobuz();
        CalatorieHandler calatorieTramvai=new CalatorieTramvai();
        CalatorieHandler calatorieTroleibuz=new CalatorieTroleibuz();
        CalatorieHandler calatorieMetrou=new CalatorieMetrou();



        calatorieTroleibuz.setCalatorieHandler(calatorieAutobuz);
        calatorieAutobuz.setCalatorieHandler(calatorieMetrou);
      //  calatorieTramvai.setCalatorieHandler(calatorieMetrou);


        System.out.println(calatorieTroleibuz.recomandaCalatorie(5));
        System.out.println(calatorieTroleibuz.recomandaCalatorie(12));
        System.out.println(calatorieTroleibuz.recomandaCalatorie(2));
        System.out.println(calatorieTroleibuz.recomandaCalatorie(4));
    }
}
/*
 Trebuie implementat un modul care sa ii spuna calatorului ce mijloc de transport trebuie sa
foloseasca in functie de distanta pe care o are de parcurs. Astfel, daca un calator are de parcurs o
distanta mai mica de 3 km, este recomandat sa mearga cu Troleibuzul. Daca are o distanta cuprinsa
intre 3 si 5 km i se recomanda sa foloseasca autobuzul, iar daca are o distanta cuprinsa intre 5 km
si 10 km, i se recomanda sa foloseasca Tramvaiul. In cazul in care distanta este mai mare decat 10
km i se recomanda sa foloseasca Metroul. Sa se implementeze acest modul in cadrul aplicatiei.
 */