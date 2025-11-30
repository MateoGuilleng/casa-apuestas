package com.mycompany.casa.apuestas;

public class EventoDeportivo {
    private String codigo;
    private String descripcion;
    private double cuotaLocal;
    private double cuotaEmpate;
    private double cuotaVisitante;

    public EventoDeportivo(String codigo, String descripcion, double cuotaLocal, double cuotaEmpate, double cuotaVisitante) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cuotaLocal = cuotaLocal;
        this.cuotaEmpate = cuotaEmpate;
        this.cuotaVisitante = cuotaVisitante;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCuotaLocal() {
        return cuotaLocal;
    }

    public double getCuotaEmpate() {
        return cuotaEmpate;
    }

    public double getCuotaVisitante() {
        return cuotaVisitante;
    }

    @Override
    public String toString() {
        return "EventoDeportivo{" +
               "codigo='" + codigo + '\'' +
               ", descripcion='" + descripcion + '\'' +
               ", cuotaLocal=" + cuotaLocal +
               ", cuotaEmpate=" + cuotaEmpate +
               ", cuotaVisitante=" + cuotaVisitante +
               '}';
    }
}
