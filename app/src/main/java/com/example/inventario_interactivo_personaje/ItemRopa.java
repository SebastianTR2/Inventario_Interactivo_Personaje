package com.example.inventario_interactivo_personaje;

public class ItemRopa {
    private String nombre;
    private String categoria;
    private int imagenRes;

    public ItemRopa(String nombre, String categoria, int imagenRes) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.imagenRes = imagenRes;
    }

    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getImagenRes() { return imagenRes; }
}

