package mx.edu.utez.tiendabot.dto;

import java.math.BigDecimal;

public class ProductoResponse {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private Long categoriaId;
    private String categoria;
    private BigDecimal porcentajeDescuento;
    private BigDecimal precioFinal;

    public ProductoResponse(Long id, String nombre,
                            BigDecimal precio, Long categoriaId,
                            String categoria,
                            BigDecimal porcentajeDescuento,
                            BigDecimal precioFinal) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoriaId = categoriaId;
        this.categoria = categoria;
        this.porcentajeDescuento = porcentajeDescuento;
        this.precioFinal = precioFinal;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }
}