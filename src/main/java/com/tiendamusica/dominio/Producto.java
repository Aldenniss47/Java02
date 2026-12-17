package com.tiendamusica.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Producto {

	//Atributos 
	private String proveedor;
	private String codigo;
	private String nombre;
	private BigDecimal precio;
	private int stock;
	private LocalDate fechaIngreso;

	//Constructor
	public Producto(String proveedor, String codigo, String nombre, BigDecimal precio, int stock,LocalDate fechaIngreso) {
	this.proveedor = proveedor;
	this.codigo = codigo;
	this.nombre = nombre;
	this.precio = precio;
	this.stock = stock;
	this.fechaIngreso = fechaIngreso;
	}

	//Metodo get
	public String getProveedor() {
		return this.proveedor;
	}
	
	public String getCodigo() {
		return this.codigo;
	}

	public String getNombre() {
		return this.nombre;
	}

	public BigDecimal getPrecio() { 
		return this.precio;
	}

	public int getStock() {
		return this.stock;
	}

	public LocalDate getfechaIngreso() {
		return this.fechaIngreso;
	}
}

	