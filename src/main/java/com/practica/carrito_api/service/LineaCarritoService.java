package com.practica.carrito_api.service;

import com.practica.carrito_api.model.LineaCarrito;
import java.util.List;

public interface LineaCarritoService {
    LineaCarrito añadirLinea(Long idCarrito, LineaCarrito linea);
    void eliminarLinea(Long idCarrito, Long idLinea);
    List<LineaCarrito> listarLineas(Long idCarrito);
}