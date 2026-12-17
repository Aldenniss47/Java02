package com.tiendamusica.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ValidadorProducto {

	//Revisa una fila: proveedor, codigo, nombre, precio, stock, fechaIngreso
   	// Devuelve la lista de errores (vacia si la fila es valida)
	public List<String> validar(String[] campos) {
        List<String> errores = new ArrayList<>();

        if (campos == null || campos.length != 6) {
            errores.add("La fila debe tener 6 campos: proveedor, codigo, nombre, precio, stock y fechaIngreso");
            return errores;
        }

        if (campos[0].trim().isEmpty()) {
            errores.add("El proveedor no puede estar vacio");
        }

        if (campos[1].trim().isEmpty()) {
            errores.add("El codigo no puede estar vacio");
        }

        if (campos[2].trim().isEmpty()) {
            errores.add("El nombre no puede estar vacio");
        }

        try {
            BigDecimal precio = new BigDecimal(campos[3].trim());
            if (precio.compareTo(BigDecimal.ZERO) <= 0) {
                errores.add("El precio debe ser un numero mayor que 0");
            }
        } catch (NumberFormatException e) {
            errores.add("El precio debe ser un numero");
        }

        try {
            int stock = Integer.parseInt(campos[4].trim());
            if (stock < 0) {
                errores.add("El stock debe ser un entero mayor o igual a 0");
            }
        } catch (NumberFormatException e) {
            errores.add("El stock debe ser un entero mayor o igual a 0");
        }

        try {
            LocalDate.parse(campos[5].trim());
        } catch (DateTimeParseException e) {
            errores.add("La fecha debe tener el formato yyyy-MM-dd");
        }

        return errores;
    }
}