package br.com.deborah.AtelieDebs.service;

import br.com.deborah.AtelieDebs.dto.CategoriaDTO;
import br.com.deborah.AtelieDebs.dto.ProdutoDTO;
import br.com.deborah.AtelieDebs.dto.ProdutoFormPageDTO;
import br.com.deborah.AtelieDebs.dto.ProdutoListPageDTO;
import br.com.deborah.AtelieDebs.mapper.CustomModelMapper;
import br.com.deborah.AtelieDebs.model.Categoria;
import br.com.deborah.AtelieDebs.model.Produto;
import br.com.deborah.AtelieDebs.repository.CategoriaRepository;
import br.com.deborah.AtelieDebs.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository; // Ainda necessário para o método save

    @Autowired
    private CategoriaService categoriaService; // Injetando CategoriaService

    @Transactional(readOnly = true)
    public ProdutoListPageDTO findAll(String nome, Long categoriaId, Pageable pageable) {
        Page<Produto> paginaDeProdutosEntity;
        boolean hasNome = nome != null && !nome.trim().isEmpty();
        boolean hasCategoria = categoriaId != null;

        if (hasNome && hasCategoria) {
            paginaDeProdutosEntity = produtoRepository.findByNomeContainingIgnoreCaseAndCategoriaId(nome, categoriaId, pageable);
        } else if (hasNome) {
            paginaDeProdutosEntity = produtoRepository.findByNomeContainingIgnoreCase(nome, pageable);
        } else if (hasCategoria) {
            paginaDeProdutosEntity = produtoRepository.findByCategoriaId(categoriaId, pageable);
        } else {
            paginaDeProdutosEntity = produtoRepository.findAll(pageable);
        }

        Page<ProdutoDTO> paginaDeProdutosDTO = paginaDeProdutosEntity.map(produto -> CustomModelMapper.parseObject(produto, ProdutoDTO.class));

        List<CategoriaDTO> todasCategorias = categoriaService.findAll();
        String nomeCategoriaFiltro = null;
        if (categoriaId != null) {
            Optional<CategoriaDTO> categoriaFiltro = categoriaService.findById(categoriaId);
            if (categoriaFiltro.isPresent()) {
                nomeCategoriaFiltro = categoriaFiltro.get().getNome();
            }
        }

        return new ProdutoListPageDTO(paginaDeProdutosDTO, nome, categoriaId, nomeCategoriaFiltro, todasCategorias);
    }

    @Transactional(readOnly = true)
    public Optional<ProdutoDTO> findById(Long id) {
        return produtoRepository.findById(id)
                .map(produto -> CustomModelMapper.parseObject(produto, ProdutoDTO.class));
    }

    @Transactional
    public ProdutoDTO save(ProdutoDTO produtoDTO) {
        Produto produto = CustomModelMapper.parseObject(produtoDTO, Produto.class);

        if (produtoDTO.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(produtoDTO.getCategoriaId())
                    .orElseThrow(() -> new RuntimeException("Categoria não encontrada com id: " + produtoDTO.getCategoriaId()));
            produto.setCategoria(categoria);
        }

        Produto produtoSalvo = produtoRepository.save(produto);
        return CustomModelMapper.parseObject(produtoSalvo, ProdutoDTO.class);
    }

    @Transactional
    public void deleteById(Long id) {
        produtoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public ProdutoFormPageDTO prepareProdutoForm(Long id) {
        ProdutoDTO produtoDTO = new ProdutoDTO();
        if (id != null) {
            produtoDTO = findById(id)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));
        }
        List<CategoriaDTO> categorias = categoriaService.findAll();
        return new ProdutoFormPageDTO(produtoDTO, categorias);
    }
}
