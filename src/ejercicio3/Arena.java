package ejercicio3;

import java.util.ArrayList;

public class Arena {
    private String nombreA;
    private String nombreB;
    private ArrayList<Personaje> equipoA;
    private ArrayList<Personaje> equipoB;

    public Arena(String nombreA, String nombreB) {
        this.nombreA = nombreA;
        this.nombreB = nombreB;
        this.equipoA = new ArrayList<>();
        this.equipoB = new ArrayList<>();
    }

    public void agregar(Personaje personaje, String equipo) {

        if (equipo.equals(nombreA)) {
            equipoA.add(personaje);
        } else if (equipo.equals(nombreB)) {
            equipoB.add(personaje);
        }

    }

    public void mostrarEquipos() {
        System.out.println(nombreA + ":");
        for (Personaje p : equipoA) {
            System.out.println("  " + p);
        }
        System.out.println(nombreB + ":");
        for (Personaje p : equipoB) {
            System.out.println("  " + p);
        }
    }

    public String combatir(int maxRondas) {

        int ronda = 1;
        while (ronda <= maxRondas) {
            System.out.println("--- Ronda "+ronda+" ---");
            turno(equipoA,  equipoB);
            turno(equipoB,  equipoA);
            ronda++;
        }

        if (hayVivos(equipoA) && hayVivos(equipoB)) {
            return "EMPATE";
        }

        if (hayVivos(equipoA) && !hayVivos(equipoB)) {
            return nombreA;
        } else {
            return nombreB;
        }
    }

    private void turno(ArrayList<Personaje> atacantes, ArrayList<Personaje> defensores) {

        Personaje primerDefensorVivo = primerVivo(defensores);
        for (int i = 0; i < defensores.size(); i++) {

            Personaje atacante = atacantes.get(i);
            boolean proximoAtacanteEstaVivo = !atacantes.get((i + 1) % atacantes.size()).estaVivo();
            if (!atacante.estaVivo() && proximoAtacanteEstaVivo)
            {
                atacante = atacantes.get((i + 1) % atacantes.size());
            }

            if (primerDefensorVivo != null)
            {
                int danio = 0;
                if (primerDefensorVivo.estaVivo())
                {
                    danio = atacante.atacar(primerDefensorVivo);
                } else {
                    System.out.println("   " + primerDefensorVivo.getNombre() + " ha caido");
                    Personaje otroDefensorVivo = primerVivo(defensores);
                    danio = atacante.atacar(otroDefensorVivo);
                }

                System.out.printf("%s (%s) -> %s: %d de danio [%d/%d]%n", atacante.getNombre(), atacante.getTipo(), primerDefensorVivo.getNombre(), danio, primerDefensorVivo.getVida(), primerDefensorVivo.getVidaMaxima());
            }

        }
    }

    private Personaje primerVivo(ArrayList<Personaje> personajes) {
        for (Personaje p : personajes) {
            if(p.estaVivo()) {
                return p;
            }
        }
        return null;
    }

    private boolean hayVivos(ArrayList<Personaje> personajes) {
        for (Personaje p : personajes) {
            if (p.estaVivo()) {
                return true;
            }
        }
        return false;
    }
}
