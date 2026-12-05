package mx.edu.utez.tiendabot.service;

import mx.edu.utez.tiendabot.dto.CategoriaResponse;
import mx.edu.utez.tiendabot.dto.ProductoResponse;
import mx.edu.utez.tiendabot.model.Categoria;
import mx.edu.utez.tiendabot.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoService productoService;

    public CategoriaService(
            CategoriaRepository categoriaRepository,
            ProductoService productoService) {

        this.categoriaRepository = categoriaRepository;
        this.productoService = productoService;
    }

    public List<CategoriaResponse> listar() {

        List<Categoria> categorias =
                categoriaRepository.findAll();

        List<CategoriaResponse> respuesta = new ArrayList<>();

        for (Categoria categoria : categorias) {

            List<ProductoResponse> productos =
                    productoService.listarPorCategoria(
                            categoria.getId());

            CategoriaResponse categoriaResponse =
                    new CategoriaResponse(
                            categoria.getId(),
                            categoria.getNombre(),
                            productos
                    );

            respuesta.add(categoriaResponse);
        }

        return respuesta;
    }
}