package model;

public abstract class Usuario {
    protected int id;
    protected String nombre;
    protected String apellido;
    protected String email;
    protected String telefono;

    public Usuario(int id, String nombre, String apellido, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
    }

    public String getFullName() {
        return nombre + " " + apellido;
    }
}

