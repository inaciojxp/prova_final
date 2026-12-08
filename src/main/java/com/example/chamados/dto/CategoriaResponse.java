package com.example.chamados.dto;

import com.example.chamados.entity.Categoria;

public record CategoriaResponse(Long id, String nome, String descricao) {

    public CategoriaResponse(Categoria categoria) {
        this(categoria.getId(), categoria.getNome(), categoria.getDescricao());
    }
}
