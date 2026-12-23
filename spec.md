# Descripcion del proyecto

Cree un sistema web para poder listar e insertar productos.   No use las imagenes indicadas en este documento, ya que son solo informativas.


## Principio de programacion.

* POO: Programacion orientada a objeto.
* SRP: Simple responsability Principles.
* DRY: Don't repeat yourself.
* KISS: Keep it simple stupid.

## datos del proyecto

* grupo: cl.escuela
* artifact (nombre del proyecto): ejemploproducto
* nombre paquete: cl.escuela.ejemploproducto

## tecnologias

* JAVA 17 (no verifique si java esta instalado, porque ya lo esta)
* Maven 3.10 (no verifique que maven esta instalado, porque ya lo esta)
* Windows 10, pero el codigo podria funcionar en Linux.
* Spring boot 4.2.1
   * JAVA
   * JAR
* Spring Web (para usar MVC)
* Thymeleaf para la vista
* Spring Data JPA
* H2 Database
* Bootstrap 5.3.9

## Base de datos

* URL: jdbc:h2:mem:baseejemplo
* base de datos H2 en memoria con el nombre: baseejemplo
* Usuario: sa
* Clave: sin clave
* Permita acceder a "H2 Web Console"
* Cree schema.sql y data.sql para que cada vez se inicie el proyecto, se cree el esquema y se agregue datos de ejemplo.

## Entidad

### Producto

La clase de entidad se va a llamar Producto y la tabla se va a llamar productos

* Id: entero autonumerico
   * Validación: El campo no es requerido.
   * Descripción: Llave primaria del producto
   * Etiqueta: Identificador
* Nombre: texto de 50 caracteres
   * Validación: El campo es requerido.
   * Descripción: El nombre del producto
   * Etiqueta: Nombre del Producto
* Precio: decimal
   * Validación: El campo es requerido.  Ademas, el precio no puede ser cero no negativo.
   * Descripción: El precio del producto
   * Etiqueta: Precio
   
## Servicios

### ProductoRepo

Esta es una interface usando extends JpaRepository<Producto, Integer>

* una funcion llamada **findAll** para listar todos los productos
* otra funcion llamada **save** para insertar un producto nuevo

## Controlador


### ProductoController

* Una funcion para llamar a una vista para listar los productos
    * Use la ruta /productos [GET]
    * Use la vista /producto/tabla.html
* una funcion para poder agregar un producto nuevo
    * Use la ruta /productos/new [GET y POST]
    * Use la vista /producto/new.html

## Vistas

* Use bootstrap como CDN

### Vistar para Producto

* una vista para mostrar una tabla con la lista de productos
    * /producto/tabla.html
    * Cuando carga la pantalla, use la funcion listar de ProductoRepo
    * Hay un boton para navegar a la siguiente pantalla (insertar)

![alt text](image.png)


* otra vista para poder insertar un nuevo productos
    * /producto/new.html
    * Un formulario con cuadros de textos para poder ingresar valores
    * Un boton para poder insertar un producto nuevo
      * Llamar a la funcion de insercion de ProductoRepo
      * Si la operacion es correcta, redireccionar a la pantalla de listado de productos
      * Si la operacion fallam muestre un mensaje de error.
    * Otro boton para poder volver a la pantalla de listado de productos
    * Un texto para poder mostrar los mensajes (por ejemplo los mensajes de error).

![alt text](image-2.png)
