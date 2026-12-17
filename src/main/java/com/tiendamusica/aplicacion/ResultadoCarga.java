package com.tiendamusica.aplicacion;

import com.tiendamusica.dominio.Producto;
import java.util.ArrayList;
import java.util.List;

public class ResultadoCarga {

    private final List<Producto> productos = new ArrayList<>();
    private final List<String> errores = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void agregarError(String error) {
        errores.add(error);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public List<String> getErrores() {
        return errores;
    }
}