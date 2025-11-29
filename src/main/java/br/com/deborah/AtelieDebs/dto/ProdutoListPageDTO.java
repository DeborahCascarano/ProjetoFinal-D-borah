package br.com.deborah.AtelieDebs.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public class ProdutoListPageDTO {
    private Page<ProdutoDTO> paginaDeProdutos;
    private String nome;
    private Long categoriaId;
    private String nomeCategoriaFiltro;
    private List<CategoriaDTO> categorias;

    // Construtor
    public ProdutoListPageDTO(Page<ProdutoDTO> paginaDeProdutos, String nome, Long categoriaId, String nomeCategoriaFiltro, List<CategoriaDTO> categorias) {
        this.paginaDeProdutos = paginaDeProdutos;
        this.nome = nome;
        this.categoriaId = categoriaId;
        this.nomeCategoriaFiltro = nomeCategoriaFiltro;
        this.categorias = categorias;
    }

    // Getters
    public Page<ProdutoDTO> getPaginaDeProdutos() {
        return paginaDeProdutos;
    }

    public String getNome() {
        return nome;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public String getNomeCategoriaFiltro() {
        return nomeCategoriaFiltro;
    }

    public List<CategoriaDTO> getCategorias() {
        return categorias;
    }

    // Setters (se necessário, mas para um DTO de retorno, getters são geralmente suficientes)
    public void setPaginaDeProdutos(Page<ProdutoDTO> paginaDeProdutos) {
        this.paginaDeProdutos = paginaDeProdutos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }

    public void setNomeCategoriaFiltro(String nomeCategoriaFiltro) {
        this.nomeCategoriaFiltro = nomeCategoriaFiltro;
    }

    public void setCategorias(List<CategoriaDTO> categorias) {
        this.categorias = categorias;
    }
}
