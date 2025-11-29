package br.com.deborah.AtelieDebs.dto;

import java.util.List;

public class ProdutoFormPageDTO {
    private ProdutoDTO produtoDTO;
    private List<CategoriaDTO> categorias;

    public ProdutoFormPageDTO(ProdutoDTO produtoDTO, List<CategoriaDTO> categorias) {
        this.produtoDTO = produtoDTO;
        this.categorias = categorias;
    }

    public ProdutoDTO getProdutoDTO() {
        return produtoDTO;
    }

    public void setProdutoDTO(ProdutoDTO produtoDTO) {
        this.produtoDTO = produtoDTO;
    }

    public List<CategoriaDTO> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<CategoriaDTO> categorias) {
        this.categorias = categorias;
    }
}
