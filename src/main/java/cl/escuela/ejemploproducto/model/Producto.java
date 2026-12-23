package cl.escuela.ejemploproducto.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Entidad que representa un producto de la tabla "productos".
 */
@Entity
@Table(name = "productos")
public class Producto {

    /** Llave primaria del producto (entero autonumerico, no requerido en los formularios). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Nombre del producto (requerido, maximo 50 caracteres). */
    @NotBlank(message = "El Nombre del Producto es requerido")
    @Size(max = 50, message = "El Nombre del Producto no puede superar los 50 caracteres")
    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;

    /** Precio del producto (requerido, no puede ser cero ni negativo). */
    @NotNull(message = "El Precio es requerido")
    @DecimalMin(value = "0.0", inclusive = false, message = "El Precio no puede ser cero ni negativo")
    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    public Producto() {
    }

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(id, producto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', precio=" + precio + "}";
    }
}
