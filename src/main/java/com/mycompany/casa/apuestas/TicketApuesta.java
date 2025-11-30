package com.mycompany.casa.apuestas;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase: TicketApuesta
 * - Atributos:
 *   - String codigo
 *   - Jugador jugador
 *   - List<LineaApuesta> lineas
 *   - double montoTotal
 * - Relación: Composición con LineaApuesta (si se elimina el ticket, se eliminan sus líneas).
 */
public class TicketApuesta {
    private String codigo;
    private Jugador jugador;
    private List<LineaApuesta> lineas; // Composición
    private double montoTotal;

    public TicketApuesta(String codigo, Jugador jugador, double montoTotal) {
        this.codigo = codigo;
        this.jugador = jugador;
        this.montoTotal = montoTotal;
        this.lineas = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public List<LineaApuesta> getLineas() {
        return lineas;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    // Implementar un método agregarLinea(LineaApuesta linea) en TicketApuesta.
    public void agregarLinea(LineaApuesta linea) {
        this.lineas.add(linea);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TicketApuesta{")
          .append("codigo='").append(codigo).append('\'')
          .append(", jugador=").append(jugador.getNombre())
          .append(", montoTotal=").append(montoTotal)
          .append(", lineas=[");
        for (LineaApuesta linea : lineas) {
            sb.append("{")
              .append("evento=").append(linea.getEvento().getDescripcion())
              .append(", pronostico=").append(linea.getPronostico())
              .append(", cuota=").append(linea.getCuotaSeleccionada())
              .append("}");
        }
        sb.append("]}");
        return sb.toString();
    }
}
