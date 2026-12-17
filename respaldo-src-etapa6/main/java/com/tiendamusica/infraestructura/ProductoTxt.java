package com.tiendamusica.infraestructura;

import com.tiendamusica.dominio.LectorProductos;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductoTxt implements LectorProductos {

    @Override
    public List<String[]> leer(String ruta) throws IOException {
        List<String[]> filas = new ArrayList<>();
        List<String> lineas = Files.readAllLines(Path.of(ruta));

        for (String linea : lineas) {
            if (linea.trim().isEmpty()) {
                continue;
            }
            // El -1 conserva los campos vacios del final, para que el validador los detecte
            filas.add(linea.split(";", -1));
        }
        return filas;
    }
}