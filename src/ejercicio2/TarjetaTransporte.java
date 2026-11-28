package ejercicio2;

import java.util.ArrayList;


/**
 * Pregunta escrita
 * En un comentario al inicio de TarjetaTransporte.java, responde en dos o tres líneas cada una:
 * 1. ¿Por qué esta clase no tiene setSaldo? ¿Qué problema concreto evitamos?
 * 1. R/ Evitamos modificar el estado interno del objeto desde otros objetos, la clase es la que maneja el estado del saldo
 * 2. ¿Qué pasaría en la prueba de encapsulamiento del main si getViajes() devolviera la lista
 * original en lugar de una copia?
 * 2. R/ Se modificaría el estado interno del objeto, ya que se estaría accediendo a la lista original y no a una copia, lo que permitiría modificarla desde fuera de la clase.
 *
 * Esto es lo que quiere decir encapsulamiento: proteger el estado interno del objeto de modificaciones externas si la lógia del negocio no lo permite.
 * Es decir sólo exponer lo que es necesario para que otros objetos puedan interactuar con él.
 */

public class TarjetaTransporte {
    public static final int TARIFA = 3000;
    public static final int TARIFA_TRANSBORDO = 500;
    public static final int VENTANA_TRANSBORDO = 60;
    public static final int SALDO_MAXIMO = 50000;
    public static final int RECARGA_MINIMA = 2000;

    private String codigo;
    private String titular;
    private int saldo;
    private boolean emergenciaUsada;
    private ArrayList<Viaje> viajes;

    public TarjetaTransporte(String codigo, String titular) {
        this.codigo = codigo;
        this.setTitular(titular);
        this.viajes = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitular() {
        return titular;
    }

    public int getSaldo() {
        return saldo;
    }

    public boolean isEmergenciaUsada() {
        return emergenciaUsada;
    }

    public void setTitular(String titular) {
        if (titular == null) {
            return;
        }

        String trimmedTitular = titular.trim();
        if (trimmedTitular.length() >= 3) {
            this.titular = trimmedTitular;
        }
    }

    public ArrayList<Viaje> getViajes() {
        return new ArrayList<>(viajes);
    }

    public boolean recargar(int monto) {

      if (monto < RECARGA_MINIMA || monto % 1000 != 0 || saldo + monto > SALDO_MAXIMO) {
          return false;
      }

      saldo += monto;

      if (saldo > 0) {
          emergenciaUsada = false;
      }

      return true;
    }

    public boolean pagarViaje(String linea, int minuto) {
        Viaje ultimoViaje = ultimoViaje();

        if (ultimoViaje != null && minuto <= ultimoViaje.getMinuto()) {
            return false;
        }

        int costo = calcularTarifa(linea, minuto);

        if (costo == TARIFA_TRANSBORDO && !this.isEmergenciaUsada()) {
            viajes.add(new Viaje(linea, minuto, costo, TipoViaje.TRANSBORDO));
            saldo -= costo;
            return true;
        }

        if (saldo >= costo) {
            viajes.add(new Viaje(linea, minuto, costo, TipoViaje.NORMAL));
            saldo -= costo;
            return true;
        } else if (!this.isEmergenciaUsada()) {
            viajes.add(new Viaje(linea, minuto, costo, TipoViaje.EMERGENCIA));
            emergenciaUsada = true;
            saldo -= costo;
            return true;
        }

        return false;
    }

    private Viaje ultimoViaje() {

        if (viajes.isEmpty()) {
            return null;
        }

        return viajes.getLast();
    }

    private int calcularTarifa(String linea, int minuto) {
        Viaje ultimoViaje = ultimoViaje();

        if (ultimoViaje != null) {
            int minutosTranscurridos = minuto - ultimoViaje.getMinuto();
            if (minutosTranscurridos <= VENTANA_TRANSBORDO && !ultimoViaje.getLinea().equals(linea)) {
                return TARIFA_TRANSBORDO;
            }
        }

        return TARIFA;
    }

    public int calcularTotalGastado() {
        int total = 0;
        for (Viaje viaje : viajes) {
            total += viaje.getValorCobrado();
        }

        return total;
    }

    public int contarViajes(String tipo) {
        int count = 0;
        for (Viaje viaje : viajes) {
            if (viaje.getTipo().toString().equals(tipo)) {
                count++;
            }
        }

        return count;
    }
}
