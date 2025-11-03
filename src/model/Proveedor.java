package model;

public class Proveedor {
    private int idProveedor;
    private String nombre;
    private String telefono;
    private String email;

    public Proveedor(int idProveedor, String nombre, String telefono, String email) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    public int getIdProveedor() { return idProveedor; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
}

