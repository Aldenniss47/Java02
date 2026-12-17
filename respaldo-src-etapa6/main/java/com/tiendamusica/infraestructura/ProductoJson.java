package com.tiendamusica.infraestructura;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.tiendamusica.dominio.LectorProductos;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ProductoJson implements LectorProductos {

    @Override
    public List<String[]> leer(String ruta) throws IOException {
        List<String[]> filas = new ArrayList<>();
        String contenido = Files.readString(Path.of(ruta));
        JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

        for (JsonElement elemento : datos) {
            JsonObject fila = elemento.getAsJsonObject();
            filas.add(new String[] {
                texto(fila, "codigo"),
                texto(fila, "nombre"),
                texto(fila, "precio")
            });
        }
        return filas;
    }

    // Devuelve el texto del campo, o vacio si el campo no existe
    private String texto(JsonObject fila, String campo) {
        if (!fila.has(campo) || fila.get(campo).isJsonNull()) {
            return "";
        }
        return fila.get(campo).getAsString();
    }
}