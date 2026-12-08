package com.example.chamados.service;

import com.example.chamados.dto.CategoriaRequest;
import com.example.chamados.dto.CategoriaResponse;
import com.example.chamados.entity.Categoria;
import com.example.chamados.exception.RecursoNaoEncontradoException;
import com.example.chamados.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponse cadastrar(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome());
        categoria.setDescricao(request.descricao());

        return new CategoriaResponse(categoriaRepository.save(categoria));
    }

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream()
                .map(categoria -> new CategoriaResponse(categoria))
                .toList();
    }

    public Categoria buscarEntidade(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada: " + id));
    }
}
