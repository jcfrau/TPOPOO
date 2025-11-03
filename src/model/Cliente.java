package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
    private String dni;
    private String direccion;
    private List<Reserva> historial = new ArrayList<>();

    public Cliente(int id, String nombre, String apellido, String email, String telefono, String dni, String direccion) {
        super(id, nombre, apellido, email, telefono);
        this.dni = dni;
        this.direccion = direccion;
    }

    public void realizarReserva(Reserva r) {
        historial.add(r);
    }

    public List<Reserva> consultarHistorial() {
        return historial;
    }
}
