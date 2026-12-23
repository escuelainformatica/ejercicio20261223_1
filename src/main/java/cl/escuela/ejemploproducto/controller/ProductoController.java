package cl.escuela.ejemploproducto.controller;

import cl.escuela.ejemploproducto.model.Producto;
import cl.escuela.ejemploproducto.repository.ProductoRepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador MVC para listar e insertar productos.
 */
@Controller
public class ProductoController {

    private final ProductoRepo productoRepo;

    public ProductoController(ProductoRepo productoRepo) {
        this.productoRepo = productoRepo;
    }

    /**
     * GET /productos: llama a la vista producto/tabla.html con la lista de productos.
     */
    @GetMapping("/productos")
    public String listar(Model model) {
        model.addAttribute("productos", productoRepo.findAll());
        return "producto/tabla";
    }

    /**
     * GET /productos/new: llama a la vista producto/new.html con el formulario vacio.
     */
    @GetMapping("/productos/new")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "producto/new";
    }

    /**
     * POST /productos/new: inserta un producto nuevo usando ProductoRepo.
     * Si la operacion es correcta redirige al listado; si falla, muestra un mensaje de error.
     */
    @PostMapping("/productos/new")
    public String insertar(@Valid Producto producto, BindingResult resultado, Model model) {
        if (resultado.hasErrors()) {
            model.addAttribute("mensaje", "Error al insertar el producto. Revise los datos ingresados.");
            return "producto/new";
        }
        try {
            productoRepo.save(producto);
        } catch (Exception ex) {
            model.addAttribute("mensaje", "Error al insertar el producto. " + ex.getMessage());
            return "producto/new";
        }
        return "redirect:/productos";
    }
}
