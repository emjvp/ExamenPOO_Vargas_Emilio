package ejercicio3;

public class Guerrero extends Personaje {
    private final int escudo;

    public Guerrero(String nombre, int vida, int ataque, int defensa, int escudo) {
        super(nombre, vida, ataque, defensa);
        this.escudo = escudo;
    }

    public Guerrero(String nombre) {
        this(nombre, 70, 14, 5, 2);
    }

    public int getEscudo() {
        return escudo;
    }

    @Override
    public String getTipo() {
        return "Guerrero";
    }

    @Override
    public int calcularDanio(Personaje objetivo) {
        int danio = this.getAtaque() - objetivo.getDefensa();
        if (danio <= 0) {
            danio = 1;
        }

        if (getVida() <= (getVidaMaxima() / 2)) {
            danio *= 2;
        }

        return danio;
    }

    @Override
    public int recibirDanio(int puntos) {

        int danioRecibido = puntos - this.escudo;
        if (danioRecibido < 0) {
            danioRecibido = 1;
        }

        return super.recibirDanio(danioRecibido);
    }
}
