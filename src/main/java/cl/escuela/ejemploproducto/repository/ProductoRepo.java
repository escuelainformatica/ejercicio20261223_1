package cl.escuela.ejemploproducto.repository;

import cl.escuela.ejemploproducto.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos de la entidad Producto (tabla "productos").
 *
 * JpaRepository ya entrega las dos funciones requeridas:
 * - findAll(): lista todos los productos.
 * - save(...): inserta un producto nuevo.
 * Por eso no hace falta declararlas nuevamente (DRY).
 */
@Repository
public interface ProductoRepo extends JpaRepository<Producto, Integer> {
}
