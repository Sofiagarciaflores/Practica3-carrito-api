package com.practica.carrito_api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "lineas_carrito")
public class LineaCarrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLinea;

    private Long idArticulo;
    private Double precioUnitario;
    private Integer numUnidades;
    private Double costeLinea;

    @ManyToOne
    @JoinColumn(name = "id_carrito", nullable = false)
    @JsonBackReference
    private Carrito carrito;

    public LineaCarrito() {}

    public Long getIdLinea() { return idLinea; }
    public void setIdLinea(Long idLinea) { this.idLinea = idLinea; }

    public Long getIdArticulo() { return idArticulo; }
    public void setIdArticulo(Long idArticulo) { this.idArticulo = idArticulo; }

    public Double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
        calcularCoste();
    }

    public Integer getNumUnidades() { return numUnidades; }
    public void setNumUnidades(Integer numUnidades) {
        this.numUnidades = numUnidades;
        calcularCoste();
    }

    public Double getCosteLinea() { return costeLinea; }
    public void setCosteLinea(Double costeLinea) { this.costeLinea = costeLinea; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    public void calcularCoste() {
        if (this.precioUnitario != null && this.numUnidades != null) {
            this.costeLinea = this.precioUnitario * this.numUnidades;
        }
    }
}