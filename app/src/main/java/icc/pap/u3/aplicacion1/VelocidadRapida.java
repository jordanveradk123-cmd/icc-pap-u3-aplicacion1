package icc.pap.u3.aplicacion1;

public class VelocidadRapida implements Velocidad {
    private final Velocidad base;

    public VelocidadRapida(Velocidad base) {
        this.base = base;
    }

    @Override
    public long pausa() {
        return Math.max(1, base.pausa() / 3);
    }
}