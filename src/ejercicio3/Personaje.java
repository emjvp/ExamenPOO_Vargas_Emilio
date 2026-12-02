package ejercicio3;

public abstract class Personaje {
    private String nombre;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    private int defensa;

    public Personaje(String nombre, int vidaMaxima, int ataque, int defensa) {
        this.nombre = nombre;
        this.vida = vidaMaxima;
        this.vidaMaxima = vidaMaxima;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public abstract String getTipo();

    public abstract int calcularDanio(Personaje objetivo);

    public int atacar(Personaje objetivo) {
        int danio = calcularDanio(objetivo);
        return objetivo.recibirDanio(danio);
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int recibirDanio(int puntos) {
        if (puntos > vida) {
            int danio = vida;
            vida = 0;
            return danio;
        }
        vida -= puntos;

        return Math.max(puntos, 1);
    }

    public void curar(int puntos) {
        if (vida > 0 ) {
            vida += puntos;
            if (vida > vidaMaxima) {
                vida = vidaMaxima;
            }
        }
    }

    public void curar() {
        curar(10);
    }

    @Override
    public String toString() {
        return getNombre() + " " + getTipo()+ " " + vida + "/" + vidaMaxima;
    }
}
