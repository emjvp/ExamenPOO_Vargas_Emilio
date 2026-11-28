package ejercicio2;

public class Viaje {
    private String linea;
    private int minuto;
    private int valorCobrado;
    private TipoViaje tipo;

    public Viaje(String linea, int minuto, int valorCobrado, TipoViaje tipo) {
        this.linea = linea;
        this.minuto = minuto;
        this.valorCobrado = valorCobrado;
        this.tipo = tipo;
    }

    public int getValorCobrado() {
        return valorCobrado;
    }

    public String getHoraTexto() {
        return String.format("%02d:%02d", minuto / 60, minuto % 60);
    }

    public String getLinea() {
        return linea;
    }

    public int getMinuto() {
        return minuto;
    }

    public TipoViaje getTipo() {
        return tipo;
    }
}
