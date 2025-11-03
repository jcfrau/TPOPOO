package model;
import model.enums.EstadoHerramienta;

public class Herramienta {
    private int idHerramienta;
    private String nombre;
    private String descripcion;
    private String marca;
    private EstadoHerramienta estado;
    private double precioPorDia;

    // asociaciones 1–1 del diagrama
    private Categoria categoria;
    private Sucursal  sucursal;
    private Proveedor proveedor;

    public Herramienta(int id, String nombre, String marca, double precioPorDia,
                       Categoria categoria, Sucursal sucursal, Proveedor proveedor) {
        this.idHerramienta = id;
        this.nombre = nombre;
        this.marca = marca;
        this.precioPorDia = precioPorDia;
        this.estado = EstadoHerramienta.DISPONIBLE;
        this.categoria = categoria;
        this.sucursal = sucursal;
        this.proveedor = proveedor;
    }

    public boolean esAlquilable() { return estado == EstadoHerramienta.DISPONIBLE; }
    public void cambiarEstado(EstadoHerramienta nuevo) { this.estado = nuevo; }

    // getters útiles
    public double getPrecioPorDia() { return precioPorDia; }
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public Sucursal getSucursal() { return sucursal; }
    public Proveedor getProveedor() { return proveedor; }
}
