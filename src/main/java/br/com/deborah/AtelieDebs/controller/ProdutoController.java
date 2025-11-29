package br.com.deborah.AtelieDebs.controller;

import br.com.deborah.AtelieDebs.dto.ProdutoDTO;
import br.com.deborah.AtelieDebs.dto.ProdutoFormPageDTO;
import br.com.deborah.AtelieDebs.dto.ProdutoListPageDTO;
import br.com.deborah.AtelieDebs.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public String listar(@RequestParam(required = false) String nome,
                         @RequestParam(required = false) Long categoriaId,
                         @PageableDefault(size = 5) Pageable pageable,
                         Model model) {
        ProdutoListPageDTO pageData = produtoService.findAll(nome, categoriaId, pageable);
        model.addAttribute("pageData", pageData);
        return "produtos/listar";
    }

    @GetMapping("/novo")
    public String novoProduto(Model model) {
        ProdutoFormPageDTO formData = produtoService.prepareProdutoForm(null);
        model.addAttribute("formData", formData);
        model.addAttribute("produtoDTO", formData.getProdutoDTO());
        model.addAttribute("categorias", formData.getCategorias()); // Adiciona a lista de categorias
        return "produtos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("produtoDTO") ProdutoDTO produtoDTO,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            // Em caso de erro, precisamos repopular o formData e as categorias para o formulário
            ProdutoFormPageDTO formData = produtoService.prepareProdutoForm(produtoDTO.getId());
            formData.setProdutoDTO(produtoDTO); // Mantém os dados preenchidos pelo usuário
            model.addAttribute("formData", formData);
            model.addAttribute("categorias", formData.getCategorias()); // Adiciona a lista de categorias
            return "produtos/formulario";
        }
        produtoService.save(produtoDTO);
        return "redirect:/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        ProdutoFormPageDTO formData = produtoService.prepareProdutoForm(id);
        model.addAttribute("formData", formData);
        model.addAttribute("produtoDTO", formData.getProdutoDTO());
        model.addAttribute("categorias", formData.getCategorias()); // Adiciona a lista de categorias
        return "produtos/formulario";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        produtoService.deleteById(id);
        return "redirect:/produtos";
    }
}
