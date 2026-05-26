package ro.ase.cts.builder01;

public class InternareBuilder implements AbstractBuilder {
    private Internare internare;

    public InternareBuilder(String nume) {
        this.internare=new Internare(nume,false,false,false,false);
    }

    @Override
    public Internare build() {
        return this.internare;
    }

    @Override
    public AbstractBuilder setNume(String nume) {
        this.internare.setNumePacient(nume);
        return this;
        //return this.internare;
    }

    @Override
    public AbstractBuilder setPatRabatabil(boolean pat) {
        return null;
    }

    @Override
    public AbstractBuilder setMicDejunInclus(boolean mic) {
        return null;
    }

    @Override
    public AbstractBuilder setPapuciCamera(boolean papu) {
        return null;
    }

    @Override
    public AbstractBuilder setHalat(boolean halat) {
        return null;
    }
}
