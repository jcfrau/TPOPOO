package model;

import model.enums.EstadoHerramienta;
import model.enums.EstadoReserva;

public class Empleado extends Usuario {
    private String legajo;
    private String username;
    private String password;

    public Empleado(int id, String nombre, String apellido, String email, String telefono,
                    String legajo, String username, String password) {
        super(id, nombre, apellido, email, telefono);
        this.legajo = legajo;
        this.username = username;
        this.password = password;
    }

    /** Marca la reserva como ACTIVA y pone las herramientas en ALQUILADA */
    public void registrarAlquiler(Reserva r) {
        r.cambiarEstado(EstadoReserva.ACTIVA);
        r.getDetalles().forEach(d -> d.getHerramienta().cambiarEstado(EstadoHerramienta.ALQUILADA));
        System.out.println("[" + legajo + "] Alquiler registrado para reserva #" + r.getIdReserva());
    }

    /** Marca la reserva como FINALIZADA y devuelve las herramientas a DISPONIBLE */
    public void registrarDevolucion(Reserva r) {
        r.cambiarEstado(EstadoReserva.FINALIZADA);
        r.getDetalles().forEach(d -> d.getHerramienta().cambiarEstado(EstadoHerramienta.DISPONIBLE));
        System.out.println("[" + legajo + "] Devolución registrada para reserva #" + r.getIdReserva());
    }
}

