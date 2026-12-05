package mx.edu.utez.tiendabot.controller;

import mx.edu.utez.tiendabot.dto.CategoriaResponse;
import mx.edu.utez.tiendabot.dto.ProductoResponse;
import mx.edu.utez.tiendabot.service.CategoriaService;
import mx.edu.utez.tiendabot.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;

    public CategoriaController(
            CategoriaService categoriaService,
            ProductoService productoService) {

        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listar() {

        return ResponseEntity.ok(categoriaService.listar());
    }

    @GetMapping("/{id}/productos")
    public ResponseEntity<List<ProductoResponse>> listarProductos(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productoService.listarPorCategoria(id));
    }
}