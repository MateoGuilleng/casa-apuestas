package com.mycompany.casa.apuestas;

public class ApuestaSimple extends Apuesta {
    private LineaApuesta lineaApuesta;

    public ApuestaSimple(double monto, Jugador jugador, LineaApuesta lineaApuesta) {
        super(monto, jugador);
        this.lineaApuesta = lineaApuesta;
    }

    @Override
    public double calcularGananciaPotencial(double monto) {
        return monto * lineaApuesta.getCuotaSeleccionada();
    }

    public LineaApuesta getLineaApuesta() {
        return lineaApuesta;
    }
}
