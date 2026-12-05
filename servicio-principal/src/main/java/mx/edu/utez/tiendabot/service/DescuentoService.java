package mx.edu.utez.tiendabot.service;

import mx.edu.utez.tiendabot.dto.DescuentoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class DescuentoService {

    private final RestTemplate restTemplate;

    @Value("${app.descuentos.url}")
    private String urlBase;

    public DescuentoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DescuentoResponse obtenerDescuento(
            BigDecimal precio, String categoria) {

        try {

            String url = urlBase
                    + "/api/descuento?precio={precio}"
                    + "&categoria={categoria}";

            DescuentoResponse respuesta =
                    restTemplate.getForObject(
                            url,
                            DescuentoResponse.class,
                            precio,
                            categoria
                    );

            if (respuesta != null
                    && respuesta.getPorcentajeDescuento() != null
                    && respuesta.getPrecioFinal() != null) {

                return respuesta;
            }

        } catch (Exception e) {

            System.out.println(
                    "Servicio de descuentos no disponible"
            );
        }

        DescuentoResponse respuesta = new DescuentoResponse();
        respuesta.setPorcentajeDescuento(BigDecimal.ZERO);
        respuesta.setPrecioFinal(precio);

        return respuesta;
    }
}