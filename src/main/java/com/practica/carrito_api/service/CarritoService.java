package com.practica.carrito_api.service;

import com.practica.carrito_api.model.Carrito;
import java.util.List;
import java.util.Optional;

public interface CarritoService {
    Carrito crear(Carrito carrito);
    List<Carrito> listar();
    Optional<Carrito> obtener(Long id);
    Carrito actualizar(Long id, Carrito carrito);
    void eliminar(Long id);
}