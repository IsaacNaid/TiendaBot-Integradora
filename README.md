# TiendaBot - Integradora Desarrollo Web

## Datos del alumno

- Alumno: Isaac Naid Garcia Benítez
- Grupo: 4B
- Universidad: UTEZ
- Materia: Desarrollo Web
- Profesor: Eliel Rodriguez

## Descripción del proyecto

TiendaBot es un sistema de consulta y registro de productos
tecnológicos mediante un bot de Telegram.

El proyecto está dividido en tres aplicaciones que se
comunican entre sí mediante peticiones HTTP.

El usuario puede consultar productos, buscar por ID,
consultar categorías y registrar nuevos productos desde
Telegram. También puede visualizar los descuentos que
corresponden a cada categoría.

## Estructura del proyecto

- bot-telegram: Bot desarrollado en Java.
- servicio-principal: API REST desarrollada con Spring Boot.
- servicio-descuentos: Servicio auxiliar desarrollado con Node.js.

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- Bean Validation
- Maven
- MySQL
- Node.js
- Express
- Telegram Bot API
- Railway
- Postman
- Git y GitHub

## Arquitectura

El bot de Telegram se ejecuta de manera local y realiza
peticiones HTTP al servicio principal desplegado en Railway.

Spring Boot se encarga de consultar y registrar los
productos en MySQL. También realiza peticiones al servicio
auxiliar para obtener los descuentos de cada producto.

```mermaid
flowchart TD
    A[Usuario en Telegram] <--> B[Bot Java local]
    B <--> C[API Spring Boot - Railway]
    C <--> D[(MySQL - Railway)]
    C <--> E[Node.js - Railway]
```

La base de datos tiene una relación de uno a muchos entre
categorías y productos, ya que una categoría puede tener
varios productos y cada producto pertenece a una categoría.

## URLs de los servicios

### Servicio principal

https://attractive-peace-production-10ac356a.up.railway.app

### Servicio auxiliar de descuentos

https://tiendabot-integradora-production.up.railway.app

### Bot de Telegram

Usuario: @test_isaacwebbot

https://t.me/test_isaacwebbot

El bot debe estar ejecutándose de manera local para
responder los mensajes de Telegram.

## Endpoints del servicio principal

| Método | Ruta | Descripción | Autenticación |
| --- | --- | --- | --- |
| GET | /api/productos | Listar productos | No |
| GET | /api/productos/{id} | Buscar producto por ID | No |
| GET | /api/categorias | Listar categorías con productos | No |
| GET | /api/categorias/{id}/productos | Consultar productos por categoría | No |
| POST | /api/productos | Registrar un producto | Basic Auth |

### Ejemplo de registro de un producto

Método: POST

Ruta: /api/productos

Content-Type: application/json

```json
{
    "nombre": "Cargador USB-C",
    "precio": 450.00,
    "categoriaId": 3
}
```

## Códigos de respuesta

| Código | Descripción |
| --- | --- |
| 200 | Consulta realizada correctamente |
| 201 | Producto registrado correctamente |
| 400 | Datos incorrectos o campos obligatorios faltantes |
| 401 | Credenciales incorrectas o no proporcionadas |
| 404 | Producto o categoría no encontrada |

## Seguridad

Las consultas GET son públicas.

Para registrar un producto mediante POST se utiliza
Basic Auth con un usuario y una contraseña configurados
mediante variables de entorno.

No se utiliza JWT, roles ni una tabla de usuarios.

Usuario de demostración: admin

La contraseña de demostración se proporciona al profesor
por separado para evitar publicar credenciales activas
en el repositorio.

## Servicio auxiliar de descuentos

El servicio auxiliar fue desarrollado con Node.js y Express.
No utiliza una base de datos, únicamente recibe el precio
y la categoría del producto para calcular el descuento.

Endpoint:

GET /api/descuento?precio=15000&categoria=Celulares

Ejemplo de respuesta:

```json
{
    "porcentajeDescuento": 10,
    "precioFinal": 13500
}
```

### Descuentos por categoría

| ID | Categoría | Descuento |
| --- | --- | --- |
| 1 | Celulares | 10% |
| 2 | Computadoras | 15% |
| 3 | Accesorios | 20% |
| 4 | Audífonos | 5% |

Si la categoría no tiene un descuento definido, se aplica
un descuento del 0%.

Si el servicio auxiliar no está disponible, Spring Boot
continúa funcionando y devuelve el precio original del
producto sin aplicar descuento.

## Comandos del bot

| Comando | Función |
| --- | --- |
| /start | Mostrar el mensaje de bienvenida |
| listar | Consultar todos los productos |
| buscar 1 | Buscar un producto por su ID |
| categorias | Consultar categorías y sus productos |
| agregar | Mostrar las instrucciones de registro |
| ayuda | Mostrar los comandos disponibles |

### Ejemplo para registrar un producto

```
agregar Cargador USB-C;450;3
```

Los datos se separan mediante punto y coma siguiendo
el formato:

```
agregar nombre;precio;categoriaId
```

El bot también muestra mensajes cuando un producto no
existe, los datos son incorrectos o no se reconoce
un comando.

## Cómo ejecutar el bot

1. Clonar el repositorio.

```bash
git clone https://github.com/IsaacNaid/TiendaBot-Integradora.git
```

2. Abrir la carpeta bot-telegram en IntelliJ IDEA.

3. Tener instalado Java 17 y cargar las dependencias
   de Maven.

4. Crear un archivo llamado token.txt junto al pom.xml
   y colocar el token proporcionado por BotFather.

5. Crear un archivo llamado credenciales.txt junto al
   pom.xml con el siguiente formato:

```
admin:TU_CONTRASENA
```

6. Verificar que ClienteApi.java tenga la URL del
   servicio principal desplegado en Railway.

7. Ejecutar Main.java desde IntelliJ IDEA.

8. Abrir Telegram y enviar un comando al bot.

También se puede ejecutar ModoConsola.java para probar
los comandos directamente desde la consola de IntelliJ
sin utilizar Telegram.

No es necesario ejecutar Spring Boot ni Node.js de
manera local, ya que ambos servicios están desplegados
en Railway.

## Variables de entorno

El servicio principal utiliza las siguientes variables:

- MYSQLHOST
- MYSQLPORT
- MYSQLDATABASE
- MYSQLUSER
- MYSQLPASSWORD
- API_USER
- API_PASSWORD
- DESCUENTOS_URL
- PORT

El servicio auxiliar utiliza PORT para configurar
el puerto de ejecución.

Los archivos token.txt y credenciales.txt están
excluidos del repositorio mediante .gitignore.

## Pruebas realizadas

- Consultas GET mediante Postman.
- Búsqueda de productos existentes e inexistentes.
- Consulta de categorías y productos relacionados.
- Registro de productos con Basic Auth.
- Registro sin credenciales y con credenciales incorrectas.
- Validación de campos obligatorios.
- Cálculo de descuentos por categoría.
- Funcionamiento sin el servicio auxiliar en pruebas locales.
- Pruebas de los comandos mediante ModoConsola.
- Pruebas de los cuatro comandos principales desde Telegram.
- Verificación de los servicios desplegados en Railway.

## Conclusión

Con este proyecto pude aplicar los conocimientos de
desarrollo de API REST, conexión a bases de datos,
seguridad y comunicación entre diferentes servicios.

La integración con Telegram permite consultar y registrar
productos sin necesidad de utilizar directamente Postman.

También pude comprobar cómo desplegar aplicaciones en
la nube y manejar errores para que el servicio principal
continúe funcionando cuando el servicio auxiliar no
está disponible.
