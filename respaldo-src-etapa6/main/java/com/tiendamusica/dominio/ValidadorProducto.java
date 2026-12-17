package com.tiendamusica.dominio;

import java.util.ArrayList;
import java.util.List;

public class ValidadorProducto {

    // Revisa los campos de una fila y devuelve la lista de errores (vacia si es valida)
    public List<String> validar(String[] campos) {
        List<String> errores = new ArrayList<>();

        if (campos == null || campos.length != 3) {
            errores.add("La fila debe tener 3 campos: codigo, nombre y precio");
            return errores;
        }

        if (campos[0].trim().isEmpty()) {
            errores.add("El codigo no puede estar vacio");
        }

        if (campos[1].trim().isEmpty()) {
            errores.add("El nombre no puede estar vacio");
        }

        try {
            double precio = Double.parseDouble(campos[2].trim());
            if (Double.isNaN(precio) || Double.isInfinite(precio) || precio <= 0) {
                errores.add("El precio debe ser un numero mayor que 0");
            }
        } catch (NumberFormatException e) {
            errores.add("El precio debe ser un numero");
        }

        return errores;
    }
}