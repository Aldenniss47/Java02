package com.tiendamusica.dominio;

import java.io.IOException;
import java.util.List;

public interface LectorProductos {

    // Lee un archivo y devuelve una fila por producto: {codigo, nombre, precio}
    List<String[]> leer(String ruta) throws IOException;
}