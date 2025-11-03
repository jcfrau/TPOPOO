package model;

public class DetalleReserva {
    private int idDetalle;
    private int cantidad;
    private double precioPorDia;
    private double subtotal;
    private Herramienta herramienta;

    public DetalleReserva(int id, Herramienta herramienta, int cantidad) {
        this.idDetalle = id;
        this.herramienta = herramienta;
        this.cantidad = cantidad;
        this.precioPorDia = herramienta.getPrecioPorDia();
        this.subtotal = precioPorDia * cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public Herramienta getHerramienta() {
        return herramienta;
    }
}

