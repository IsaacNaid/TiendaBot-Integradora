package mx.edu.utez.tiendabot.service;

import mx.edu.utez.tiendabot.dto.DescuentoResponse;
import mx.edu.utez.tiendabot.dto.ProductoRequest;
import mx.edu.utez.tiendabot.dto.ProductoResponse;
import mx.edu.utez.tiendabot.excepcion.RecursoNoEncontradoException;
import mx.edu.utez.tiendabot.model.Categoria;
import mx.edu.utez.tiendabot.model.Producto;
import mx.edu.utez.tiendabot.repository.CategoriaRepository;
import mx.edu.utez.tiendabot.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final DescuentoService descuentoService;

    public ProductoService(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository,
            DescuentoService descuentoService) {

        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.descuentoService = descuentoService;
    }

    public List<ProductoResponse> listar() {

        List<Producto> productos = productoRepository.findAll();
        List<ProductoResponse> respuesta = new ArrayList<>();

        for (Producto producto : productos) {
            respuesta.add(convertirResponse(producto));
        }

        return respuesta;
    }

    public ProductoResponse buscarPorId(Long id) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Producto no encontrado"));

        return convertirResponse(producto);
    }

    public List<ProductoResponse> listarPorCategoria(Long categoriaId) {

        if (!categoriaRepository.existsById(categoriaId)) {
            throw new RecursoNoEncontradoException(
                    "Categoria no encontrada");
        }

        List<Producto> productos =
                productoRepository.findByCategoriaId(categoriaId);

        List<ProductoResponse> respuesta = new ArrayList<>();

        for (Producto producto : productos) {
            respuesta.add(convertirResponse(producto));
        }

        return respuesta;
    }

    public ProductoResponse agregar(ProductoRequest request) {

        Categoria categoria = categoriaRepository
                .findById(request.getCategoriaId())
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Categoria no encontrada"));

        Producto producto = new Producto();

        producto.setNombre(request.getNombre().trim());
        producto.setPrecio(request.getPrecio());
        producto.setCategoria(categoria);

        Producto guardado = productoRepository.save(producto);

        return convertirResponse(guardado);
    }

    private ProductoResponse convertirResponse(Producto producto) {

        DescuentoResponse descuento =
                descuentoService.obtenerDescuento(
                        producto.getPrecio(),
                        producto.getCategoria().getNombre()
                );

        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getCategoria().getId(),
                producto.getCategoria().getNombre(),
                descuento.getPorcentajeDescuento(),
                descuento.getPrecioFinal()
        );
    }
}