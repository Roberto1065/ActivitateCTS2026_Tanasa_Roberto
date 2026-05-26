package ro.ase.cts.builder01;

public interface AbstractBuilder {
    Internare build();
    AbstractBuilder setNume(String nume);
    AbstractBuilder setPatRabatabil(boolean pat);
    AbstractBuilder setMicDejunInclus(boolean mic);
    AbstractBuilder setPapuciCamera(boolean papu);
    AbstractBuilder setHalat(boolean halat);

}
