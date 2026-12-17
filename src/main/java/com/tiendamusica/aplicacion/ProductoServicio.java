package com.tiendamusica.aplicacion;

import com.tiendamusica.dominio.LectorProductos;
import com.tiendamusica.dominio.Producto;
import com.tiendamusica.dominio.ValidadorProducto;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ProductoServicio {

    private final LectorProductos lector;
    private final ValidadorProducto validador;

    public ProductoServicio(LectorProductos lector, ValidadorProducto validador) {
        this.lector = lector;
        this.validador = validador;
    }

    // Caso de uso: leer el archivo, validar cada fila y separar validos de errores
    public ResultadoCarga cargar(String ruta) throws IOException {
        ResultadoCarga resultado = new ResultadoCarga();
        List<String[]> filas = lector.leer(ruta);

        int numeroFila = 0;
        for (String[] campos : filas) {
            numeroFila++;
            List<String> errores = validador.validar(campos);

            if (errores.isEmpty()) {
                resultado.agregarProducto(new Producto(
                        campos[0].trim(),
                        campos[1].trim(),
                        campos[2].trim(),
                        new BigDecimal(campos[3].trim()),
                        Integer.parseInt(campos[4].trim()),
                        LocalDate.parse(campos[5].trim())));
            } else {
                for (String error : errores) {
                    resultado.agregarError("Fila " + numeroFila + ": " + error);
                }
            }
        }
        return resultado;
    }
}