/*
TAD Reserva
Datos que guarda:
- sala: Sala, la sala asociada a la reserva.
- cliente: String, el nombre del cliente.
- personas: int, la cantidad de personas.
- horaInicio: int, la hora entera de inicio.
- horaFin: int, la hora entera de finalización.

Operaciones que ofrece:
- Reserva(Sala sala, String cliente, int personas, int horaInicio, int horaFin):
  recibe esos cinco datos y crea la reserva.
- getSala(): no recibe parámetros y devuelve Sala.
- getCliente(): no recibe parámetros y devuelve String.
- getHoraInicio(): no recibe parámetros y devuelve int.
- getHoraFin(): no recibe parámetros y devuelve int.
- calcularDuracion(): no recibe parámetros y devuelve int.
- calcularCosto(): no recibe parámetros y devuelve double.
- seCruzaCon(Reserva otra): recibe otra reserva y devuelve boolean.
*/
package ejercicio1;

public class Reserva {
    private Sala sala;
    private String cliente;
    private int personas;
    private int horaInicio;
    private int horaFin;

    public Reserva(Sala sala, String cliente, int personas, int horaInicio, int horaFin) {
        this.sala = sala;
        this.cliente = cliente;
        this.personas = personas;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }


    public int calcularDuracion() {
        return horaFin - horaInicio;
    }

    public double calcularCosto() {

        int duracion = calcularDuracion();
        if (duracion >= 4) {
            return duracion * sala.getPrecioHora() * 0.9; // 10% discount
        }

        return duracion * sala.getPrecioHora();

    }

    public boolean seCruzaCon(Reserva otra) {
      return otra.sala == sala && (horaInicio < otra.horaFin && horaFin > otra.horaInicio);
    }

    public Sala getSala() {
        return sala;
    }

    public String getCliente() {
        return cliente;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getHoraFin() {
        return horaFin;
    }
}
