import model.*;
import model.enums.*;
import model.interfaz.VentanaPersonalizada;

import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Categoria catElectricas = new Categoria(1, "Herramientas Eléctricas", "Herramientas que funcionan con electricidad");
        Sucursal sucursalCentro = new Sucursal(1, "Sucursal Centro", "Av. Corrientes 1234", "114567890");
        Proveedor proveedorBosch = new Proveedor(1, "Bosch Argentina", "1133224455", "contacto@bosch.com");

        Herramienta taladro = new Herramienta(1, "Taladro Bosch", "Bosch", 2500, catElectricas, sucursalCentro, proveedorBosch);
        Herramienta amoladora = new Herramienta(2, "Amoladora Makita", "Makita", 3000, catElectricas, sucursalCentro, proveedorBosch);

        Cliente cliente = new Cliente(1, "Juan", "Frau", "juan@mail.com", "115555555", "40123456", "Av. Siempre Viva 123");
        Empleado empleado = new Empleado(99, "Santi", "Torres", "santi@tool.com", "117777777", "LEG-001", "santit", "clave123");

        Reserva reserva = new Reserva(1, new Date(), new Date());
        DetalleReserva detalle1 = new DetalleReserva(1, taladro, 2);
        DetalleReserva detalle2 = new DetalleReserva(2, amoladora, 1);

        reserva.agregarDetalle(detalle1);
        reserva.agregarDetalle(detalle2);

        cliente.realizarReserva(reserva);

        System.out.println("✅ Reserva creada por " + cliente.getFullName());
        System.out.println("Total estimado: $" + reserva.calcularTotal());

        empleado.registrarAlquiler(reserva);


        double total = reserva.calcularTotal();
        Pago pago = new Pago(1, MetodoPago.MERCADOPAGO, total);
        pago.confirmar();

        Factura factura = new Factura(1, total);
        factura.generarPDF();
        factura.enviarA(cliente.getFullName() + "@gmail.com");


        empleado.registrarDevolucion(reserva);


        System.out.println("\n🔎 Estado final de la reserva: " + reserva.getEstado());
        System.out.println("Taladro: " + taladro.getNombre() + " → " + taladro.esAlquilable());
        System.out.println("Amoladora: " + amoladora.getNombre() + " → " + amoladora.esAlquilable());

        new VentanaPersonalizada();
    }

}
