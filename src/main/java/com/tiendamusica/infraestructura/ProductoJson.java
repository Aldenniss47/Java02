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
                texto(fila, "proveedor"),
                texto(fila, "codigo"),
                texto(fila, "nombre"),
                texto(fila, "precio"),
                texto(fila, "stock"),
                texto(fila, "fechaIngreso")
            });
        }
        return filas;
    }

    // Devuelve el texto del campo, o vacio si no existe o no es un valor simple
    private String texto(JsonObject fila, String campo) {
        JsonElement valor = fila.get(campo);
        if (valor == null || valor.isJsonNull() || !valor.isJsonPrimitive()) {
            return "";
        }
        return valor.getAsString();
    }
}