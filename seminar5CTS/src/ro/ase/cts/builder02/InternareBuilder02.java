package ro.ase.cts.builder02;

public class InternareBuilder02 implements AbstractBuilder02 {
    private boolean patRabatabil;
    private boolean micDejunInclus;
    private boolean papuciCamera;
    private boolean halat;

    @Override
    public Internare build(String nume) {
        this.numePacient = nume;
        //return this;
    }

    @Override
    public AbstractBuilder02 setNume(String nume) {
        return null;
    }

    @Override
    public AbstractBuilder02 setPatRabatabil(boolean pat) {
        return null;
    }

    @Override
    public AbstractBuilder02 setMicDejunInclus(boolean mic) {
        return null;
    }

    @Override
    public AbstractBuilder02 setPapuciCamera(boolean papu) {
        return null;
    }

    @Override
    public AbstractBuilder02 setHalat(boolean halat) {
        return null;
    }
}
