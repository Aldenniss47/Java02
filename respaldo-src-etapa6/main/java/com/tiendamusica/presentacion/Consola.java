package com.tiendamusica.presentacion;

import com.tiendamusica.dominio.Producto;
import java.util.List;
import java.util.Locale;

public class Consola {

    public void mostrarUso() {
        System.out.println("Uso: java com.tiendamusica.App <archivo> <tipo>");
        System.out.println("  archivo: ruta del archivo (por ejemplo datos\\productos.txt)");
        System.out.println("  tipo:    TXT o JSON");
    }

    public void mostrarProductos(List<Producto> productos) {
        System.out.println("Productos cargados (" + productos.size() + ")");
        int contador = 0;
        for (Producto producto : productos) {
            contador++;
            System.out.println(" " + contador + ")" +
                               " " + producto.getCodigo() +
                               " " + producto.getNombre() +
                               " " + String.format(Locale.US, "%.2f", producto.getPrecio())
                              );
        }
    }

    public void mostrarErrores(List<String> errores) {
        if (errores.isEmpty()) {
            return;
        }
        System.out.println();
        System.out.println("Errores encontrados (" + errores.size() + ")");
        for (String error : errores) {
            System.out.println(" " + error);
        }
    }

    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}