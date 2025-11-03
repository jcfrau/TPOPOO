package model;
import java.util.Date;

public class Factura {
    private int idFactura;
    private Date fechaEmision;
    private double total;
    private String numero;

    public Factura(int id, double total) {
        this.idFactura = id;
        this.total = total;
        this.fechaEmision = new Date();
        this.numero = "FAC-" + id;
    }

    public void generarPDF() {
        System.out.println("Generando PDF de la factura " + numero);
    }

    public void enviarA(String email) {
        System.out.println("Factura enviada a " + email);
    }
}
