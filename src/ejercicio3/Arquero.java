package ejercicio3;

public class Arquero extends Personaje {
    private int disparos;

    public Arquero(String nombre, int vida, int ataque, int defensa) {
        super(nombre, vida, ataque, defensa);
    }

    public int getDisparos() {
        return disparos;
    }

    @Override
    public String getTipo() {
        return "Arquero";
    }

    @Override
    public int calcularDanio(Personaje objetivo) {

        disparos++;
        int danio = this.getAtaque() - (objetivo.getDefensa() / 2);
        if (disparos % 3 == 0) {
            return danio * 2;
        }

        if (danio <= 0) {
            return 1;
        }

        return danio;
    }
}
