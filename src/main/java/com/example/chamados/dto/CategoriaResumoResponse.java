package com.example.chamados.dto;

import com.example.chamados.entity.Categoria;

public record CategoriaResumoResponse(Long id, String nome) {

    public CategoriaResumoResponse(Categoria categoria) {
        this(categoria.getId(), categoria.getNome());
    }
}
