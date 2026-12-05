package bot;

// ============================================================
//  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)
//
//  Por ahora es un ECO: responde exactamente lo mismo que le
//  escribas. Sirve para comprobar que tu bot ya quedo conectado
//  y respondiendo en Telegram.
//
//  Mas adelante, este metodo responder() es donde va la logica
//  de tu integradora: pedirle los datos a tu API con ClienteApi
//  y armar la respuesta.
// ============================================================

import org.json.JSONArray;
import org.json.JSONObject;
import java.math.BigDecimal;
import java.io.IOException;

public class LogicaBot {

    // ClienteApi ya viene listo para cuando tu API exista:
    // con el vas a pedir datos (get) y a crear (post).
    private final ClienteApi api = new ClienteApi();

    public String responder(String mensaje) {

        // Se reemplaza el ECO por los comandos de la tienda.
        mensaje = mensaje.trim();

        if (mensaje.isEmpty()) {
            return mostrarAyuda();
        }

        String[] partes = mensaje.split("\\s+", 2);
        String comando = partes[0].toLowerCase();

        try {

            switch (comando) {

                case "/start":
                case "ayuda":
                case "/ayuda":
                    return mostrarAyuda();

                case "listar":
                case "/listar":
                    return listarProductos();

                case "buscar":
                case "/buscar":

                    if (partes.length < 2) {
                        return "Escribe el ID del producto.\nEjemplo: buscar 1";
                    }

                    return buscarProducto(partes[1]);

                case "categorias":
                case "/categorias":
                    return listarCategorias();

                case "agregar":
                case "/agregar":

                    if (partes.length < 2) {
                        return "Para agregar un producto escribe:\n"
                                + "agregar nombre;precio;categoriaId\n\n"
                                + "Ejemplo: agregar Webcam HP;900;3\n\n"
                                + "Categorias disponibles:\n"
                                + "1. Celulares\n"
                                + "2. Computadoras\n"
                                + "3. Accesorios\n"
                                + "4. Audífonos";
                    }

                    return agregarProducto(partes[1]);

                default:
                    return "Comando no reconocido.\n"
                            + mostrarAyuda();
            }

        } catch (NumberFormatException e) {
            return "Error: verifica que el ID y el precio sean numeros.";

        } catch (IOException e) {
            return "No se pudo completar la peticion. "
                    + "Revisa la conexion con la API o las credenciales.";

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La peticion fue interrumpida.";

        } catch (Exception e) {
            return "Ocurrio un error al procesar tu solicitud.";
        }
    }

    // Muestra los comandos disponibles.
    private String mostrarAyuda() {

        return "Bienvenido a TiendaBot\n\n"
                + "Tienda de productos tecnologicos\n\n"
                + "Comandos disponibles:\n\n"
                + "listar - Ver todos los productos\n"
                + "buscar 1 - Buscar un producto por ID\n"
                + "categorias - Ver categorias y productos\n"
                + "agregar - Registrar un producto\n"
                + "ayuda - Mostrar los comandos";
    }

    // Consulta todos los productos de la API.
    private String listarProductos()
            throws IOException, InterruptedException {

        String json = api.get("/api/productos");

        if (json == null) {
            return "No se encontraron productos.";
        }

        JSONArray productos = new JSONArray(json);

        if (productos.length() == 0) {
            return "No hay productos registrados.";
        }

        StringBuilder respuesta = new StringBuilder();

        respuesta.append("CATALOGO DE PRODUCTOS\n\n");

        for (int i = 0; i < productos.length(); i++) {

            JSONObject producto = productos.getJSONObject(i);

            respuesta.append(formatoProducto(producto));
            respuesta.append("\n--------------------\n\n");
        }

        return respuesta.toString();
    }

    // Busca un producto por su ID.
    private String buscarProducto(String dato)
            throws IOException, InterruptedException {

        long id = Long.parseLong(dato.trim());

        if (id <= 0) {
            return "El ID debe ser mayor a cero.";
        }

        String json = api.get("/api/productos/" + id);

        if (json == null) {
            return "No se encontro un producto con el ID " + id;
        }

        JSONObject producto = new JSONObject(json);

        return "PRODUCTO ENCONTRADO\n\n"
                + formatoProducto(producto);
    }

    // Consulta las categorias con sus productos.
    private String listarCategorias()
            throws IOException, InterruptedException {

        String json = api.get("/api/categorias");

        if (json == null) {
            return "No se encontraron categorias.";
        }

        JSONArray categorias = new JSONArray(json);

        if (categorias.length() == 0) {
            return "No hay categorias registradas.";
        }

        StringBuilder respuesta = new StringBuilder();

        respuesta.append("CATEGORIAS DE TIENDABOT\n\n");

        for (int i = 0; i < categorias.length(); i++) {

            JSONObject categoria = categorias.getJSONObject(i);

            respuesta.append("ID: ")
                    .append(categoria.getLong("id"))
                    .append("\n");

            respuesta.append("Categoria: ")
                    .append(categoria.getString("nombre"))
                    .append("\n\n");

            JSONArray productos = categoria.getJSONArray("productos");

            if (productos.length() == 0) {
                respuesta.append("Sin productos registrados.\n");
            }

            for (int j = 0; j < productos.length(); j++) {

                JSONObject producto = productos.getJSONObject(j);

                respuesta.append("- ")
                        .append(producto.getString("nombre"))
                        .append(" | $")
                        .append(producto.getBigDecimal("precioFinal"))
                        .append("\n");
            }

            respuesta.append("\n--------------------\n\n");
        }

        return respuesta.toString();
    }

    // Registra un producto mediante POST con Basic Auth.
    private String agregarProducto(String datos)
            throws IOException, InterruptedException {

        String[] campos = datos.split(";", -1);

        if (campos.length != 3) {
            return "Formato incorrecto.\n"
                    + "Ejemplo: agregar Webcam HP;900;3";
        }

        String nombre = campos[0].trim();

        if (nombre.isEmpty()) {
            return "El nombre del producto es obligatorio.";
        }

        BigDecimal precio = new BigDecimal(campos[1].trim());
        long categoriaId = Long.parseLong(campos[2].trim());

        if (precio.compareTo(BigDecimal.ZERO) <= 0) {
            return "El precio debe ser mayor a cero.";
        }

        if (categoriaId <= 0) {
            return "El ID de la categoria debe ser mayor a cero.";
        }

        JSONObject producto = new JSONObject();

        producto.put("nombre", nombre);
        producto.put("precio", precio);
        producto.put("categoriaId", categoriaId);

        int estado = api.post("/api/productos", producto.toString());

        switch (estado) {

            case 201:
                return "Producto registrado correctamente.\n\n"
                        + "Nombre: " + nombre + "\n"
                        + "Precio: $" + precio + "\n"
                        + "Categoria ID: " + categoriaId;

            case 400:
                return "Datos invalidos. Revisa la informacion del producto.";

            case 401:
                return "Usuario o contrasena incorrectos.";

            case 404:
                return "La categoria indicada no existe.";

            default:
                return "No se pudo registrar el producto.\n"
                        + "Codigo de respuesta: " + estado;
        }
    }

    // Organiza los datos de un producto para mostrarlos en Telegram.
    private String formatoProducto(JSONObject producto) {

        return "ID: " + producto.getLong("id") + "\n"
                + "Producto: " + producto.getString("nombre") + "\n"
                + "Categoria: " + producto.getString("categoria") + "\n"
                + "Precio original: $" + producto.getBigDecimal("precio") + "\n"
                + "Descuento: " + producto.getBigDecimal("porcentajeDescuento") + "%\n"
                + "Precio final: $" + producto.getBigDecimal("precioFinal") + "\n";
    }
}