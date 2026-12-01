package ejercicio3;

public class Mago extends Personaje {
    public static final int COSTO_HECHIZO = 15;
    private int mana;

    public Mago(String nombre, int vida, int ataque, int defensa, int mana) {
        super(nombre, vida, ataque, defensa);
        this.mana = mana;
    }

    public Mago(String nombre) {
        this(nombre, 40, 10, 2, 30);
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String getTipo() {
        return "Mago";
    }

    @Override
    public int calcularDanio(Personaje objetivo) {

        if(mana >= COSTO_HECHIZO){
            mana -= COSTO_HECHIZO;
            return this.getAtaque() * 2;
        }

         //medita
        mana += 10;

        // golpe de bastón
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + " mana " + mana;
    }
}
