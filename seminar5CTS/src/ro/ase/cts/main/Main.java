package ro.ase.cts.main;

import ro.ase.cts.builder01.AbstractBuilder;
import ro.ase.cts.builder01.Internare;
import ro.ase.cts.builder01.InternareBuilder;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Internare internare1=new Internare();
        internare1.setNumePacient("Georgel");
        internare1.setPatRabatabil(true);
        Internare internare2=new Internare();
        internare2.setNumePacient("Georgica");
        internare2.setPatRabatabil(true);

        AbstractBuilder builder=new InternareBuilder("Georgica");
        Internare internare3=builder.build();
    }
}