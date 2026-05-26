package ro.ase.cts.builder02;

import ro.ase.cts.builder02.Internare;

public interface AbstractBuilder02 {

    Internare build(String nume);
    AbstractBuilder02 setNume(String nume);
    AbstractBuilder02 setPatRabatabil(boolean pat);
    AbstractBuilder02 setMicDejunInclus(boolean mic);
    AbstractBuilder02 setPapuciCamera(boolean papu);
    AbstractBuilder02 setHalat(boolean halat);
    
}
