package com.tiendamusica.infraestructura;

import com.tiendamusica.dominio.LectorProductos;

public class FabricaLector {

    // Devuelve el lector segun el tipo de archivo (TXT o JSON)
    public LectorProductos crear(String tipo) {
        if (tipo.equalsIgnoreCase("TXT")) {
            return new ProductoTxt();
        }
        if (tipo.equalsIgnoreCase("JSON")) {
            return new ProductoJson();
        }
        throw new IllegalArgumentException("Tipo de archivo no soportado: " + tipo + " (use TXT o JSON)");
    }
}