const express = require("express");

const app = express();
const PORT = process.env.PORT || 3000;

app.get("/api/descuento", (req, res) => {

    const precio = Number(req.query.precio);
    const categoria = req.query.categoria;

    if (!Number.isFinite(precio) || precio <= 0 || !categoria) {
        return res.status(400).json({
            mensaje: "El precio y la categoria son obligatorios"
        });
    }

    let porcentajeDescuento = 0;

    switch (categoria) {

        case "Celulares":
            porcentajeDescuento = 10;
            break;

        case "Computadoras":
            porcentajeDescuento = 15;
            break;

        case "Accesorios":
            porcentajeDescuento = 20;
            break;

        case "Audífonos":
            porcentajeDescuento = 5;
            break;

        default:
            porcentajeDescuento = 0;
    }

    const descuento = precio * porcentajeDescuento / 100;

    const precioFinal = Number(
        (precio - descuento).toFixed(2)
    );

    res.json({
        porcentajeDescuento: porcentajeDescuento,
        precioFinal: precioFinal
    });
});

app.listen(PORT, "0.0.0.0", () => {
    console.log("Servicio de descuentos iniciado en puerto " + PORT);
});