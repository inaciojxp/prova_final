package com.example.chamados.dto;

import com.example.chamados.entity.Chamado;
import com.example.chamados.entity.Prioridade;
import com.example.chamados.entity.Status;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        Status status,
        LocalDateTime dataAbertura,
        CategoriaResumoResponse categoria
) {

    public ChamadoResponse(Chamado chamado) {
        this(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                new CategoriaResumoResponse(chamado.getCategoria())
        );
    }
}
