package ejercicio1;

import java.util.ArrayList;

public class Coworking {
    public static final int HORA_APERTURA = 8;
    public static final int HORA_CIERRE = 20;

    private String nombre;
    private ArrayList<Sala> salas;
    private ArrayList<Reserva> reservas;

    public Coworking(String nombre) {
        this.nombre = nombre;
        this.salas = new ArrayList<>();
        this.reservas = new ArrayList<>();
    }

    public void agregarSala(Sala sala) {
        salas.add(sala);
    }

    public Sala buscarSala(String nombre) {

        for (Sala sala : salas) {
            if (sala.getNombre().equals(nombre)) {
                return sala;
            }
        }

        return null;
    }

    public String reservar(String nombreSala, String cliente, int personas, int inicio, int fin) {

        Sala sala = buscarSala(nombreSala);
        if (sala == null) {
            return "ERROR: la sala " + nombreSala + " no existe";
        }

        if (inicio < HORA_APERTURA || fin > HORA_CIERRE || inicio >= fin) {
            return "ERROR: horario fuera de rango";
        }

        if (personas <= 0 || personas > sala.getCapacidad()) {
            return String.format("ERROR: capacidad excedida (max %d)", sala.getCapacidad());
        }

        Reserva nuevaReserva = new Reserva(sala, cliente, personas, inicio, fin);
        for (Reserva reserva : reservas) {
          if (reserva.seCruzaCon(nuevaReserva)) {
            return String.format("ERROR: la sala %s (%d - %d)", reserva.getCliente(), reserva.getHoraInicio(), reserva.getHoraFin());
          }
        }

        reservas.add(nuevaReserva);
        return String.format("OK: costo %.0f", nuevaReserva.calcularCosto());
    }

    public boolean cancelar(String nombreSala, int horaInicio) {

        Sala salaBuscada = buscarSala(nombreSala);
        if (salaBuscada == null) {
            return false;
        }

        for (Reserva reserva : reservas) {
            if (reserva.getSala() == salaBuscada && reserva.getHoraInicio() == horaInicio) {
                reservas.remove(reserva);
                return true;
            }
        }

        return false;
    }

    public int horasReservadas(String nombreSala) {

        Sala salaBuscada = buscarSala(nombreSala);
        int totalHoras = 0;
        for (Reserva reserva : reservas) {
            if (reserva.getSala() == salaBuscada) {
                totalHoras += reserva.calcularDuracion();
            }
        }

        return totalHoras;
    }

    public double calcularOcupacion(String nombreSala) {
        int horasDeAtencion = HORA_CIERRE - HORA_APERTURA;
        int horasReservadas = horasReservadas(nombreSala);
        return (horasReservadas * 100.0) / horasDeAtencion;
    }

    public double ingresosSala(String nombreSala) {

        Sala salaBuscada = buscarSala(nombreSala);
        double ingresos = 0;

        for (Reserva reserva : reservas) {
            if (reserva.getSala() == salaBuscada) {
                ingresos += reserva.calcularCosto();
            }
        }

        return ingresos;
    }

    public double ingresosTotales() {
        double totalIngresos = 0;
        for (Reserva reserva : reservas) {
            totalIngresos += reserva.calcularCosto();
        }

        return totalIngresos;
    }

    public Sala salaMasRentable() {
        double nuevoMaximo = 0;
        Sala salaMasRentable = null;
        for (Sala sala : salas) {
            double ingresos = ingresosSala(sala.getNombre());
            if (ingresos > nuevoMaximo) {
                nuevoMaximo = ingresos;
                salaMasRentable = sala;
            }
        }
        return salaMasRentable;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Sala> getSalas() {
        return salas;
    }
}
