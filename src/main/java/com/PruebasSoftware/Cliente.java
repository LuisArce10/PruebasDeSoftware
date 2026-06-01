package com.PruebasSoftware;

public class Cliente {
    private int id;
    private String nombre;
    private String correo;
    private boolean activo;
    
    //Comentario prueba1

    public Cliente(int id, String nombre, String correo, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.activo = activo;
    }

    public Cliente(boolean activo, String correo, int id, String nombre) {
        this(id, nombre, correo, activo);
    }

    public boolean isActivo() {
        return activo;
    }

    public String getCorreo() {
        return correo;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
