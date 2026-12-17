package com.tiendamusica;

import com.tiendamusica.aplicacion.ProductoServicio;
import com.tiendamusica.aplicacion.ResultadoCarga;
import com.tiendamusica.dominio.LectorProductos;
import com.tiendamusica.dominio.ValidadorProducto;
import com.tiendamusica.infraestructura.FabricaLector;
import com.tiendamusica.presentacion.Consola;
import java.io.IOException;

public class App {

    public static void main(String[] args) {
        Consola consola = new Consola();

        if (args.length != 2) {
            consola.mostrarUso();
            return;
        }

        String ruta = args[0];
        String tipo = args[1];

        try {
            LectorProductos lector = new FabricaLector().crear(tipo);
            ProductoServicio servicio = new ProductoServicio(lector, new ValidadorProducto());
            ResultadoCarga resultado = servicio.cargar(ruta);

            consola.mostrarProductos(resultado.getProductos());
            consola.mostrarErrores(resultado.getErrores());
        } catch (IllegalArgumentException e) {
            consola.mostrarError(e.getMessage());
        } catch (IOException e) {
            consola.mostrarError("No se pudo leer el archivo " + ruta);
        } catch (Exception e) {
            consola.mostrarError("El archivo presenta problemas de lectura " + e.getMessage());
        }
    }
}