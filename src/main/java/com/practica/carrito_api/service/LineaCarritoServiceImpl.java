package com.practica.carrito_api.service;

import com.practica.carrito_api.model.Carrito;
import com.practica.carrito_api.model.LineaCarrito;
import com.practica.carrito_api.repository.CarritoRepository;
import com.practica.carrito_api.repository.LineaCarritoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class LineaCarritoServiceImpl implements LineaCarritoService {

    private final LineaCarritoRepository lineaRepo;
    private final CarritoRepository carritoRepo;

    public LineaCarritoServiceImpl(LineaCarritoRepository lineaRepo,
                                   CarritoRepository carritoRepo) {
        this.lineaRepo = lineaRepo;
        this.carritoRepo = carritoRepo;
    }

    @Override
    @Transactional
    public LineaCarrito añadirLinea(Long idCarrito, LineaCarrito linea) {
        Carrito carrito = carritoRepo.findById(idCarrito)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado: " + idCarrito));
        linea.calcularCoste();
        linea.setCarrito(carrito);
        LineaCarrito guardada = lineaRepo.save(linea);
        carrito.getLineas().add(guardada);
        carrito.recalcularTotal();
        carritoRepo.save(carrito);
        return guardada;
    }

    @Override
    @Transactional
    public void eliminarLinea(Long idCarrito, Long idLinea) {
        Carrito carrito = carritoRepo.findById(idCarrito)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado: " + idCarrito));
        LineaCarrito linea = lineaRepo.findById(idLinea)
                .orElseThrow(() -> new RuntimeException("Línea no encontrada: " + idLinea));
        if (!linea.getCarrito().getIdCarrito().equals(idCarrito))
            throw new RuntimeException("La línea no pertenece a este carrito");
        carrito.getLineas().remove(linea);
        lineaRepo.delete(linea);
        carrito.recalcularTotal();
        carritoRepo.save(carrito);
    }

    @Override
    public List<LineaCarrito> listarLineas(Long idCarrito) {
        if (!carritoRepo.existsById(idCarrito))
            throw new RuntimeException("Carrito no encontrado: " + idCarrito);
        return lineaRepo.findByCarritoIdCarrito(idCarrito);
    }
}