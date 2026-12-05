package mx.edu.utez.tiendabot.config;

import mx.edu.utez.tiendabot.model.Categoria;
import mx.edu.utez.tiendabot.model.Producto;
import mx.edu.utez.tiendabot.repository.CategoriaRepository;
import mx.edu.utez.tiendabot.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public DatosIniciales(
            CategoriaRepository categoriaRepository,
            ProductoRepository productoRepository) {

        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) {

        if (categoriaRepository.count() == 0) {

            Categoria celulares = categoriaRepository.save(
                    new Categoria("Celulares"));

            Categoria computadoras = categoriaRepository.save(
                    new Categoria("Computadoras"));

            Categoria accesorios = categoriaRepository.save(
                    new Categoria("Accesorios"));

            Categoria audifonos = categoriaRepository.save(
                    new Categoria("Audífonos"));

            productoRepository.save(new Producto(
                    "iPhone 15",
                    new BigDecimal("15000.00"),
                    celulares));

            productoRepository.save(new Producto(
                    "Samsung Galaxy S24",
                    new BigDecimal("13000.00"),
                    celulares));

            productoRepository.save(new Producto(
                    "Laptop Lenovo",
                    new BigDecimal("12500.00"),
                    computadoras));

            productoRepository.save(new Producto(
                    "MacBook Air",
                    new BigDecimal("22000.00"),
                    computadoras));

            productoRepository.save(new Producto(
                    "Mouse Logitech",
                    new BigDecimal("500.00"),
                    accesorios));

            productoRepository.save(new Producto(
                    "Teclado mecanico",
                    new BigDecimal("1200.00"),
                    accesorios));

            productoRepository.save(new Producto(
                    "AirPods",
                    new BigDecimal("3500.00"),
                    audifonos));

            productoRepository.save(new Producto(
                    "Audifonos JBL",
                    new BigDecimal("1500.00"),
                    audifonos));

            System.out.println("Datos iniciales registrados correctamente");

        } else {

            System.out.println("Ya existen categorias registradas");
        }
    }
}