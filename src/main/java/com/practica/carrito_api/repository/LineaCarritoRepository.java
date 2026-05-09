package com.practica.carrito_api.repository;

import com.practica.carrito_api.model.LineaCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LineaCarritoRepository extends JpaRepository<LineaCarrito, Long> {
    List<LineaCarrito> findByCarritoIdCarrito(Long idCarrito);
}