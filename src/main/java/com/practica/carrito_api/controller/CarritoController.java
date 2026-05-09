package com.practica.carrito_api.controller;

import com.practica.carrito_api.model.Carrito;
import com.practica.carrito_api.model.LineaCarrito;
import com.practica.carrito_api.service.CarritoService;
import com.practica.carrito_api.service.LineaCarritoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/carritos")
public class CarritoController {

    private final CarritoService carritoService;
    private final LineaCarritoService lineaService;

    public CarritoController(CarritoService carritoService,
                             LineaCarritoService lineaService) {
        this.carritoService = carritoService;
        this.lineaService = lineaService;
    }

    @PostMapping
    public ResponseEntity<Carrito> crear(@RequestBody Carrito carrito) {
        Carrito creado = carritoService.crear(carrito);
        return ResponseEntity
                .created(URI.create("/carritos/" + creado.getIdCarrito()))
                .body(creado);
    }

    @GetMapping
    public List<Carrito> listar() {
        return carritoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carrito> obtener(@PathVariable Long id) {
        return carritoService.obtener(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Carrito> actualizar(@PathVariable Long id,
                                              @RequestBody Carrito carrito) {
        try {
            return ResponseEntity.ok(carritoService.actualizar(id, carrito));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            carritoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ── Líneas de carrito ──────────────────────────────────────

    @PostMapping("/{id}/lineas")
    public ResponseEntity<LineaCarrito> añadirLinea(@PathVariable Long id,
                                                    @RequestBody LineaCarrito linea) {
        try {
            LineaCarrito creada = lineaService.añadirLinea(id, linea);
            return ResponseEntity
                    .created(URI.create("/carritos/" + id + "/lineas/" + creada.getIdLinea()))
                    .body(creada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}/lineas/{idLinea}")
    public ResponseEntity<Void> eliminarLinea(@PathVariable Long id,
                                              @PathVariable Long idLinea) {
        try {
            lineaService.eliminarLinea(id, idLinea);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/lineas")
    public ResponseEntity<List<LineaCarrito>> listarLineas(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(lineaService.listarLineas(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}