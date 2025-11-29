package br.com.deborah.AtelieDebs.service;

import br.com.deborah.AtelieDebs.dto.CategoriaDTO;
import br.com.deborah.AtelieDebs.mapper.CustomModelMapper;
import br.com.deborah.AtelieDebs.model.Categoria;
import br.com.deborah.AtelieDebs.repository.CategoriaRepository;
import br.com.deborah.AtelieDebs.service.exceptions.CategoryHasProductsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional(readOnly = true)
    public List<CategoriaDTO> findAll() {
        List<Categoria> categorias = categoriaRepository.findAll();
        return categorias.stream()
                .map(this::convertToDtoWithCount)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<CategoriaDTO> findById(Long id) {
        return categoriaRepository.findById(id)
                .map(this::convertToDtoWithCount);
    }

    @Transactional
    public CategoriaDTO save(CategoriaDTO categoriaDTO) {
        Categoria categoria = CustomModelMapper.parseObject(categoriaDTO, Categoria.class);
        categoria = categoriaRepository.save(categoria);
        return convertToDtoWithCount(categoria);
    }

    @Transactional
    public void deleteById(Long id) {
        Optional<Categoria> categoriaOptional = categoriaRepository.findById(id);
        if (categoriaOptional.isPresent()) {
            Categoria categoria = categoriaOptional.get();
            if (categoria.getProdutos() != null && !categoria.getProdutos().isEmpty()) {
                throw new CategoryHasProductsException("Não é possível excluir a categoria '" + categoria.getNome() + "' pois ela possui produtos vinculados.");
            }
            categoriaRepository.deleteById(id);
        } else {
            // Opcional: lançar uma exceção se a categoria não for encontrada
            throw new IllegalArgumentException("Categoria não encontrada com o ID: " + id);
        }
    }

    private CategoriaDTO convertToDtoWithCount(Categoria categoria) {
        CategoriaDTO dto = CustomModelMapper.parseObject(categoria, CategoriaDTO.class);
        if (categoria.getProdutos() != null) {
            dto.setQuantidadeProdutos(categoria.getProdutos().size());
        } else {
            dto.setQuantidadeProdutos(0);
        }
        return dto;
    }
}
