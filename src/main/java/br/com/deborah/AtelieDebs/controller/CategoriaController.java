package br.com.deborah.AtelieDebs.controller;

import br.com.deborah.AtelieDebs.dto.CategoriaDTO;
import br.com.deborah.AtelieDebs.service.CategoriaService;
import br.com.deborah.AtelieDebs.service.exceptions.CategoryHasProductsException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.findAll());
        return "categorias/listar";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("categoriaDTO", new CategoriaDTO());
        return "categorias/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("categoriaDTO") CategoriaDTO categoriaDTO,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categoriaDTO", categoriaDTO);
            return "categorias/formulario";
        }
        categoriaService.save(categoriaDTO);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        categoriaService.findById(id).ifPresent(categoriaDTO -> {
            model.addAttribute("categoriaDTO", categoriaDTO);
        });
        return "categorias/formulario";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoriaService.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Categoria excluída com sucesso!");
        } catch (CategoryHasProductsException | IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/categorias";
    }
}
