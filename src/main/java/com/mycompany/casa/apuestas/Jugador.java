package com.mycompany.casa.apuestas;

import java.util.ArrayList;
import java.util.List;
import com.mycompany.casa.apuestas.TicketApuesta;

public class Jugador extends Persona {
    private String id;
    private double saldo;
    private List<TicketApuesta> tickets; // Asociación con TicketApuesta (un jugador realiza muchos tickets).

    public Jugador(String id, String nombre, double saldo) {
        super(nombre);
        this.id = id;
        this.saldo = saldo;
        this.tickets = new ArrayList<>();
    }

    @Override
    public String getIdentificador() {
        return id;
    }

    public String getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        }
    }

    public boolean retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    public List<TicketApuesta> getTickets() {
        return tickets;
    }

    public void addTicket(TicketApuesta ticket) {
        this.tickets.add(ticket);
    }
}
