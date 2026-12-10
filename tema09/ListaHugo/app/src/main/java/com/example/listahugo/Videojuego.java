package com.example.listahugo;

public class Videojuego {
    private final int id;
    private final String titulo;
    private final String plataforma;
    private final String imagen;

    public Videojuego(int id, String titulo, String plataforma, String imagen) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.imagen = imagen;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getImagen() {
        return imagen;
    }
}
