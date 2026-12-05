package mx.edu.utez.tiendabot.dto;

import java.math.BigDecimal;

public class DescuentoResponse {

    private BigDecimal porcentajeDescuento;
    private BigDecimal precioFinal;

    public DescuentoResponse() {
    }

    public BigDecimal getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(BigDecimal porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(BigDecimal precioFinal) {
        this.precioFinal = precioFinal;
    }
}