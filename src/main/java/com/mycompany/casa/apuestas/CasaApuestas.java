/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.casa.apuestas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase: CasaDeApuestas
 * - Atributos:
 *   - String nombre
 *   - List<Jugador> jugadores
 *   - List<EventoDeportivo> eventos
 *   - List<TicketApuesta> tickets
 * - Relación: Agregación con Jugador y EventoDeportivo.
 */
public class CasaApuestas {

    private String nombre;
    private List<Jugador> jugadores; // Agregación
    private List<EventoDeportivo> eventos; // Agregación
    private List<TicketApuesta> tickets; // Agregación (se completa en Actividad 2)
    private Scanner scanner; // Para la entrada del usuario

    public CasaApuestas(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
        this.eventos = new ArrayList<>();
        this.tickets = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public List<EventoDeportivo> getEventos() {
        return eventos;
    }

    public List<TicketApuesta> getTickets() {
        return tickets;
    }

    public void addJugador(Jugador jugador) {
        this.jugadores.add(jugador);
    }

    public void addEventoDeportivo(EventoDeportivo evento) {
        this.eventos.add(evento);
    }

    public void addTicketApuesta(TicketApuesta ticket) {
        this.tickets.add(ticket);
    }

    private void registrarJugador() {
        System.out.println("\n--- Registrar Jugador ---");
        System.out.print("Ingrese ID del jugador: ");
        String id = scanner.nextLine();

        // Validar si el jugador ya existe
        for (Jugador j : jugadores) {
            if (j.getId().equals(id)) {
                System.out.println("Error: Ya existe un jugador con ese ID.");
                return;
            }
        }

        System.out.print("Ingrese nombre del jugador: ");
        String nombre = scanner.nextLine();
        double saldo = -1;
        while (saldo < 0) {
            System.out.print("Ingrese saldo inicial del jugador: ");
            try {
                saldo = Double.parseDouble(scanner.nextLine());
                if (saldo < 0) {
                    System.out.println("El saldo no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número para el saldo.");
            }
        }

        Jugador nuevoJugador = new Jugador(id, nombre, saldo);
        addJugador(nuevoJugador);
        System.out.println("Jugador " + nombre + " registrado exitosamente con ID: " + id + " y saldo: " + saldo);
    }

    private void registrarEventoDeportivo() {
        System.out.println("\n--- Registrar Evento Deportivo ---");
        System.out.print("Ingrese código del evento: ");
        String codigo = scanner.nextLine();

        // Validar si el evento ya existe
        for (EventoDeportivo e : eventos) {
            if (e.getCodigo().equals(codigo)) {
                System.out.println("Error: Ya existe un evento con ese código.");
                return;
            }
        }

        System.out.print("Ingrese descripción del evento (ej. 'EquipoA vs EquipoB'): ");
        String descripcion = scanner.nextLine();

        double cuotaLocal = -1, cuotaEmpate = -1, cuotaVisitante = -1;

        while (cuotaLocal < 0) {
            System.out.print("Ingrese cuota para victoria local: ");
            try {
                cuotaLocal = Double.parseDouble(scanner.nextLine());
                if (cuotaLocal < 0) System.out.println("La cuota no puede ser negativa.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número.");
            }
        }

        while (cuotaEmpate < 0) {
            System.out.print("Ingrese cuota para empate: ");
            try {
                cuotaEmpate = Double.parseDouble(scanner.nextLine());
                if (cuotaEmpate < 0) System.out.println("La cuota no puede ser negativa.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número.");
            }
        }

        while (cuotaVisitante < 0) {
            System.out.print("Ingrese cuota para victoria visitante: ");
            try {
                cuotaVisitante = Double.parseDouble(scanner.nextLine());
                if (cuotaVisitante < 0) System.out.println("La cuota no puede ser negativa.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número.");
            }
        }

        EventoDeportivo nuevoEvento = new EventoDeportivo(codigo, descripcion, cuotaLocal, cuotaEmpate, cuotaVisitante);
        addEventoDeportivo(nuevoEvento);
        System.out.println("Evento '" + descripcion + "' registrado exitosamente con código: " + codigo);
    }

    private void crearTicketApuesta() {
        System.out.println("\n--- Crear Ticket de Apuesta ---");

        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados. Por favor, registre uno primero.");
            return;
        }
        if (eventos.isEmpty()) {
            System.out.println("No hay eventos deportivos registrados. Por favor, registre uno primero.");
            return;
        }

        // Seleccionar Jugador
        System.out.println("Jugadores disponibles:");
        for (int i = 0; i < jugadores.size(); i++) {
            System.out.println((i + 1) + ". " + jugadores.get(i).getNombre() + " (ID: " + jugadores.get(i).getId() + ", Saldo: " + jugadores.get(i).getSaldo() + ")");
        }
        Jugador jugadorSeleccionado = null;
        while (jugadorSeleccionado == null) {
            System.out.print("Seleccione el número del jugador: ");
            try {
                int indexJugador = Integer.parseInt(scanner.nextLine()) - 1;
                if (indexJugador >= 0 && indexJugador < jugadores.size()) {
                    jugadorSeleccionado = jugadores.get(indexJugador);
                } else {
                    System.out.println("Número de jugador inválido.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número.");
            }
        }

        // Seleccionar tipo de apuesta
        int tipoApuesta = -1;
        while (tipoApuesta < 1 || tipoApuesta > 2) {
            System.out.println("\nTipo de apuesta:");
            System.out.println("1. Simple");
            System.out.println("2. Múltiple");
            System.out.print("Seleccione una opción: ");
            try {
                tipoApuesta = Integer.parseInt(scanner.nextLine());
                if (tipoApuesta < 1 || tipoApuesta > 2) {
                    System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número.");
            }
        }

        List<LineaApuesta> lineasApuesta = new ArrayList<>();
        double montoTotalApuesta = -1;

        if (tipoApuesta == 1) { // Apuesta Simple
            // Seleccionar Evento Deportivo
            System.out.println("\nEventos deportivos disponibles:");
            for (int i = 0; i < eventos.size(); i++) {
                EventoDeportivo evento = eventos.get(i);
                System.out.println((i + 1) + ". " + evento.getDescripcion() + " (Código: " + evento.getCodigo() +
                                   " - Cuotas: L:" + evento.getCuotaLocal() +
                                   ", E:" + evento.getCuotaEmpate() +
                                   ", V:" + evento.getCuotaVisitante() + ")");
            }
            EventoDeportivo eventoSeleccionado = null;
            while (eventoSeleccionado == null) {
                System.out.print("Seleccione el número del evento: ");
                try {
                    int indexEvento = Integer.parseInt(scanner.nextLine()) - 1;
                    if (indexEvento >= 0 && indexEvento < eventos.size()) {
                        eventoSeleccionado = eventos.get(indexEvento);
                    } else {
                        System.out.println("Número de evento inválido.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Por favor ingrese un número.");
                }
            }

            // Seleccionar Pronóstico
            TipoPronostico pronosticoSeleccionado = null;
            while (pronosticoSeleccionado == null) {
                System.out.println("\nSeleccione su pronóstico:");
                System.out.println("1. LOCAL");
                System.out.println("2. EMPATE");
                System.out.println("3. VISITANTE");
                System.out.print("Opción: ");
                String opcionPronostico = scanner.nextLine();
                switch (opcionPronostico) {
                    case "1":
                        pronosticoSeleccionado = TipoPronostico.LOCAL;
                        break;
                    case "2":
                        pronosticoSeleccionado = TipoPronostico.EMPATE;
                        break;
                    case "3":
                        pronosticoSeleccionado = TipoPronostico.VISITANTE;
                        break;
                    default:
                        System.out.println("Opción de pronóstico inválida.");
                }
            }
            lineasApuesta.add(new LineaApuesta(eventoSeleccionado, pronosticoSeleccionado));

            // Monto de la apuesta
            while (montoTotalApuesta < 0 || montoTotalApuesta > jugadorSeleccionado.getSaldo()) {
                System.out.print("Ingrese el monto de la apuesta: ");
                try {
                    montoTotalApuesta = Double.parseDouble(scanner.nextLine());
                    if (montoTotalApuesta < 0) {
                        System.out.println("El monto de la apuesta no puede ser negativo.");
                    } else if (montoTotalApuesta > jugadorSeleccionado.getSaldo()) {
                        System.out.println("Saldo insuficiente. Saldo actual: " + jugadorSeleccionado.getSaldo());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Por favor ingrese un número.");
                }
            }

        } else { // Apuesta Múltiple
            boolean agregarMasEventos = true;
            while (agregarMasEventos) {
                System.out.println("\nEventos deportivos disponibles para apuesta múltiple:");
                for (int i = 0; i < eventos.size(); i++) {
                    EventoDeportivo evento = eventos.get(i);
                    System.out.println((i + 1) + ". " + evento.getDescripcion() + " (Código: " + evento.getCodigo() +
                                       " - Cuotas: L:" + evento.getCuotaLocal() +
                                       ", E:" + evento.getCuotaEmpate() +
                                       ", V:" + evento.getCuotaVisitante() + ")");
                }
                EventoDeportivo eventoSeleccionado = null;
                while (eventoSeleccionado == null) {
                    System.out.print("Seleccione el número del evento para agregar a la apuesta: ");
                    try {
                        int indexEvento = Integer.parseInt(scanner.nextLine()) - 1;
                        if (indexEvento >= 0 && indexEvento < eventos.size()) {
                            eventoSeleccionado = eventos.get(indexEvento);
                        } else {
                            System.out.println("Número de evento inválido.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Por favor ingrese un número.");
                    }
                }

                TipoPronostico pronosticoSeleccionado = null;
                while (pronosticoSeleccionado == null) {
                    System.out.println("\nSeleccione su pronóstico para " + eventoSeleccionado.getDescripcion() + ":");
                    System.out.println("1. LOCAL");
                    System.out.println("2. EMPATE");
                    System.out.println("3. VISITANTE");
                    System.out.print("Opción: ");
                    String opcionPronostico = scanner.nextLine();
                    switch (opcionPronostico) {
                        case "1":
                            pronosticoSeleccionado = TipoPronostico.LOCAL;
                            break;
                        case "2":
                            pronosticoSeleccionado = TipoPronostico.EMPATE;
                            break;
                        case "3":
                            pronosticoSeleccionado = TipoPronostico.VISITANTE;
                            break;
                        default:
                            System.out.println("Opción de pronóstico inválida.");
                    }
                }
                lineasApuesta.add(new LineaApuesta(eventoSeleccionado, pronosticoSeleccionado));

                System.out.print("¿Desea agregar otro evento a la apuesta múltiple? (s/n): ");
                agregarMasEventos = scanner.nextLine().equalsIgnoreCase("s");
            }

            // Monto de la apuesta para apuesta múltiple
            while (montoTotalApuesta < 0 || montoTotalApuesta > jugadorSeleccionado.getSaldo()) {
                System.out.print("Ingrese el monto de la apuesta múltiple: ");
                try {
                    montoTotalApuesta = Double.parseDouble(scanner.nextLine());
                    if (montoTotalApuesta < 0) {
                        System.out.println("El monto de la apuesta no puede ser negativo.");
                    } else if (montoTotalApuesta > jugadorSeleccionado.getSaldo()) {
                        System.out.println("Saldo insuficiente. Saldo actual: " + jugadorSeleccionado.getSaldo());
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Por favor ingrese un número.");
                }
            }
        }

        // Descontar saldo del jugador
        jugadorSeleccionado.retirar(montoTotalApuesta);

        String codigoTicket = "T" + (tickets.size() + 1);
        TicketApuesta ticket = new TicketApuesta(codigoTicket, jugadorSeleccionado, montoTotalApuesta);
        Apuesta apuesta;

        if (tipoApuesta == 1) {
            apuesta = new ApuestaSimple(montoTotalApuesta, jugadorSeleccionado, lineasApuesta.get(0));
            ticket.agregarLinea(lineasApuesta.get(0));
        } else {
            apuesta = new ApuestaMultiple(montoTotalApuesta, jugadorSeleccionado, lineasApuesta);
            for (LineaApuesta linea : lineasApuesta) {
                ticket.agregarLinea(linea);
            }
        }

        System.out.println("Ganancia potencial de esta apuesta: " + apuesta.calcularGananciaPotencial(montoTotalApuesta));

        // Agregar ticket a la casa de apuestas y al jugador
        addTicketApuesta(ticket);
        jugadorSeleccionado.addTicket(ticket);

        System.out.println("Ticket de apuesta " + (tipoApuesta == 1 ? "simple" : "múltiple") + " creado exitosamente con código: " + codigoTicket);
    }

    private void listarTicketsRegistrados() {
        System.out.println("\n--- Tickets Registrados ---");
        if (tickets.isEmpty()) {
            System.out.println("No hay tickets de apuesta registrados.");
            return;
        }
        for (TicketApuesta ticket : tickets) {
            System.out.println(ticket);
        }
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n--- " + nombre + " - Menú Principal ---");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Registrar evento deportivo");
            System.out.println("3. Crear ticket de apuesta");
            System.out.println("4. Listar tickets registrados");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    registrarJugador();
                    break;
                case 2:
                    registrarEventoDeportivo();
                    break;
                case 3:
                    crearTicketApuesta();
                    break;
                case 4:
                    listarTicketsRegistrados();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    public static void main(String[] args) {
        CasaApuestas betMaster = new CasaApuestas("BetMaster Console");
        betMaster.mostrarMenu();
    }
}
