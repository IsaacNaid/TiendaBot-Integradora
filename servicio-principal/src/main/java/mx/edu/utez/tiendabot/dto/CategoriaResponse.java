package mx.edu.utez.tiendabot.dto;

import java.util.List;

public class CategoriaResponse {

    private Long id;
    private String nombre;
    private List<ProductoResponse> productos;

    public CategoriaResponse(Long id, String nombre,
                             List<ProductoResponse> productos) {
        this.id = id;
        this.nombre = nombre;
        this.productos = productos;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<ProductoResponse> getProductos() {
        return productos;
    }
}