package com.example.ecommerse.pojos;

public class Proveedor extends Persona {
    private Integer id_proveedor;
    private String contacto;
    private String telefono;

    public Proveedor(String nombre, String contacto, String telefono, String correo, Integer activo) {
        super(nombre, correo, activo);
        this.id_proveedor = null;
        this.contacto = contacto;
        this.telefono = telefono;
    }

    public Proveedor(Integer id_proveedor, String nombre, String contacto, String telefono, String correo, Integer activo) {
        super(nombre, correo, activo);
        this.id_proveedor = id_proveedor;
        this.contacto = contacto;
        this.telefono = telefono;
    }

    public Integer getId_proveedor() { return id_proveedor; }
    public void setId_proveedor(Integer id_proveedor) { this.id_proveedor = id_proveedor; }

    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return this.getNombre();
    }
}
