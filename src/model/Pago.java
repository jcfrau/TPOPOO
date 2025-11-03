package model;
import java.util.Date;
import model.enums.MetodoPago;

public class Pago {
    private int idPago;
    private Date fechaPago;
    private MetodoPago metodo;
    private double montoTotal;

    public Pago(int idPago, MetodoPago metodo, double montoTotal) {
        this.idPago = idPago;
        this.metodo = metodo;
        this.montoTotal = montoTotal;
        this.fechaPago = new Date();
    }

    public void confirmar() {
        System.out.println("Pago confirmado: " + metodo + " por $" + montoTotal);
    }
}
