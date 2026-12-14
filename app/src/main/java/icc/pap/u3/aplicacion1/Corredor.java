package icc.pap.u3.aplicacion1;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Corredor {

    final String nombre;
    final Color color;
    int x;
    private Velocidad velocidad;

    public Corredor(String nombre, int x, Color color) {
        this.nombre = nombre;
        this.x = x;
        this.color = color;
        this.velocidad = new VelocidadNormal(); // por defecto normal
    }

    public int paso() {
        return ThreadLocalRandom.current().nextInt(3, 12);
    }

    // la pausa viene del decorador y no de un random suelto
    public long pausa() {
        return velocidad.pausa();
    }

    public Velocidad getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(Velocidad velocidad) {
        this.velocidad = velocidad;
    }

    // True si ya tiene turbo
    public boolean tieneTurbo() {
        return velocidad instanceof VelocidadRapida;
    }

    // Aplica o quita el decorador
    public void alternarTurbo() {
        if (tieneTurbo()) {
            velocidad = new VelocidadNormal();
        } else {
            velocidad = new VelocidadRapida(new VelocidadNormal());
        }
    }

    public Corredor copiar(String name) {
        Corredor clon = new Corredor(name, this.x, this.color);
        // El clon hereda la velocidad del original
        clon.setVelocidad(this.velocidad);
        return clon;
    }
}