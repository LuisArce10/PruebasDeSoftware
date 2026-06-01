package com.PruebasSoftware;
//Comentario prueba desde la rama develop 
public class Libro {
    private int id;
    private String titulo;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
}
