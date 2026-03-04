package com.tienda.controller;

import com.tienda.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/listado")
    public String inicio(Model model) {

        var categorias = categoriaService.getCategorias(false);
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());

        return "/categorias/listado";
    }
}

//linea 1 a 25 semana 3, filmina 16







@Autowired
private MessageSource messageSource;

@PostMapping("/guardar")
public String guardar(@Valid Categoria categoria, @RequestParam MultipartFile imagenFile, RedirectAttributes redirectAttributes) {

    categoriaService.save(categoria, imagenFile);

    redirectAttributes.addFlashAttribute("exito",
            messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));

    return "redirect:/categoria/listado";
}

@PostMapping("/eliminar")
public String eliminar(@RequestParam Integer idCategoria, RedirectAttributes redirectAttributes) {

    String titulo = "exito";
    String detalle = "mensaje.eliminado";

    try {
        categoriaService.delete(idCategoria);

    } catch (IllegalArgumentException e) {
        // Captura la excepción de argumento inválido para el mensaje de "no existe"
        titulo = "error";
        detalle = "categoria.error1";

    } catch (IllegalStateException e) {
        // Captura la excepción de estado ilegal para el mensaje de "datos asociados"
        titulo = "error";
        detalle = "categoria.error2";

    } catch (Exception e) {
        // Captura cualquier otra excepción inesperada
        titulo = "error";
        detalle = "categoria.error3";
    }

    redirectAttributes.addFlashAttribute(titulo,
            messageSource.getMessage(detalle, null, Locale.getDefault()));

    return "redirect:/categoria/listado";
}

@GetMapping("/modificar/{idCategoria}")
public String modificar(@PathVariable("idCategoria") Integer idCategoria, Model model, RedirectAttributes redirectAttributes) {

    Optional<Categoria> categoriaOpt = categoriaService.getCategoria(idCategoria);

    if (categoriaOpt.isEmpty()) {
        redirectAttributes.addFlashAttribute("error",
                messageSource.getMessage("categoria.error1", null, Locale.getDefault()));
        return "redirect:/categoria/listado";
    }

    model.addAttribute("categoria", categoriaOpt.get());
    return "/categoria/modificar";
}
// de la 36 a la 93, semana 04, filmina 17