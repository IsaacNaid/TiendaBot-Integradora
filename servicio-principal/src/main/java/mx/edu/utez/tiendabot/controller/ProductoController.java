package mx.edu.utez.tiendabot.controller;

import jakarta.validation.Valid;
import mx.edu.utez.tiendabot.dto.ProductoRequest;
import mx.edu.utez.tiendabot.dto.ProductoResponse;
import mx.edu.utez.tiendabot.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar() {

        return ResponseEntity.ok(productoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> agregar(
            @Valid @RequestBody ProductoRequest request) {

        ProductoResponse producto =
                productoService.agregar(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(producto);
    }
}