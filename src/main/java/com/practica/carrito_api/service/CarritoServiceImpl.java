package com.practica.carrito_api.service;

import com.practica.carrito_api.model.Carrito;
import com.practica.carrito_api.repository.CarritoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CarritoServiceImpl implements CarritoService {

    private final CarritoRepository carritoRepository;

    public CarritoServiceImpl(CarritoRepository carritoRepository) {
        this.carritoRepository = carritoRepository;
    }

    @Override
    public Carrito crear(Carrito carrito) {
        carrito.setTotalPrecio(0.0);
        return carritoRepository.save(carrito);
    }

    @Override
    public List<Carrito> listar() {
        return carritoRepository.findAll();
    }

    @Override
    public Optional<Carrito> obtener(Long id) {
        return carritoRepository.findById(id);
    }

    @Override
    public Carrito actualizar(Long id, Carrito datosNuevos) {
        Carrito carrito = carritoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado: " + id));
        carrito.setIdUsuario(datosNuevos.getIdUsuario());
        carrito.setCorreoUsuario(datosNuevos.getCorreoUsuario());
        return carritoRepository.save(carrito);
    }

    @Override
    public void eliminar(Long id) {
        if (!carritoRepository.existsById(id))
            throw new RuntimeException("Carrito no encontrado: " + id);
        carritoRepository.deleteById(id);
    }
}