package com.mycompany.casa.apuestas;

public class LineaApuesta {
    private EventoDeportivo evento;
    private TipoPronostico pronostico;
    private double cuotaSeleccionada;

    public LineaApuesta(EventoDeportivo evento, TipoPronostico pronostico) {
        this.evento = evento;
        this.pronostico = pronostico;
        // Asignar cuotaSeleccionada basado en el pronostico
        switch (pronostico) {
            case LOCAL:
                this.cuotaSeleccionada = evento.getCuotaLocal();
                break;
            case EMPATE:
                this.cuotaSeleccionada = evento.getCuotaEmpate();
                break;
            case VISITANTE:
                this.cuotaSeleccionada = evento.getCuotaVisitante();
                break;
        }
    }

    public EventoDeportivo getEvento() {
        return evento;
    }

    public TipoPronostico getPronostico() {
        return pronostico;
    }

    public double getCuotaSeleccionada() {
        return cuotaSeleccionada;
    }
}
