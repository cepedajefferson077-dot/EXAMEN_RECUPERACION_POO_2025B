package org.example.modelo;

public class Cliente extends Persona {
    private int id;       // id_cliente en la BD
    private String rol;
    private boolean estado;

    // Constructor con id (para leer desde BD)
    public Cliente(int id, String cedula, String nombres, String apellidos,
                   String email, String telefono, String rol, boolean estado) {
        super(cedula, nombres, apellidos, email, telefono);
        this.id = id;
        this.rol = rol;
        this.estado = estado;
    }

    // Constructor sin id (para crear nuevos clientes)
    public Cliente(String cedula, String nombres, String apellidos,
                   String email, String telefono, String rol, boolean estado) {
        super(cedula, nombres, apellidos, email, telefono);
        this.rol = rol;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return super.toString() + " - Rol: " + rol + " - Estado: " + (estado ? "Activo" : "Inactivo");
    }
}
