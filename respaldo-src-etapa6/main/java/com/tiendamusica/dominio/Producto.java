package com.tiendamusica.dominio;

public class Producto {

    //Atributos
    private String codigo;
    private String nombre;
    private double precio;

    //Constructor
    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    //Metodos get
    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }
}