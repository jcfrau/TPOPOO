package model;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.enums.EstadoReserva;

public class Reserva {
    private int idReserva;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoReserva estado;
    private String observaciones;
    private List<DetalleReserva> detalles;

    public Reserva(int id, Date inicio, Date fin) {
        this.idReserva = id;
        this.fechaInicio = inicio;
        this.fechaFin = fin;
        this.estado = EstadoReserva.PENDIENTE;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(DetalleReserva d) {
        detalles.add(d);
    }

    public double calcularTotal() {
        return detalles.stream().mapToDouble(DetalleReserva::getSubtotal).sum();
    }

    public void cambiarEstado(EstadoReserva nuevo) {
        this.estado = nuevo;
    }
    public int getIdReserva() { return idReserva; }
    public java.util.List<DetalleReserva> getDetalles() { return detalles; }
    public EstadoReserva getEstado() { return estado; }

}

