package com.mycompany.casa.apuestas;

import java.util.ArrayList;
import java.util.List;

public class ApuestaMultiple extends Apuesta {
    private List<LineaApuesta> lineasApuesta;

    public ApuestaMultiple(double monto, Jugador jugador, List<LineaApuesta> lineasApuesta) {
        super(monto, jugador);
        this.lineasApuesta = new ArrayList<>(lineasApuesta);
    }

    @Override
    public double calcularGananciaPotencial(double monto) {
        double productoCuotas = 1.0;
        for (LineaApuesta linea : lineasApuesta) {
            productoCuotas *= linea.getCuotaSeleccionada();
        }
        return monto * productoCuotas;
    }

    public List<LineaApuesta> getLineasApuesta() {
        return lineasApuesta;
    }
}
