package com.example.chamados.dto;

import com.example.chamados.entity.Prioridade;
import com.example.chamados.entity.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ChamadoUpdateRequest(
        @NotBlank(message = "O título é obrigatório")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String titulo,

        @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
        String descricao,

        @NotBlank(message = "O local é obrigatório")
        @Size(max = 255, message = "O local deve ter no máximo 255 caracteres")
        String local,

        @NotNull(message = "A prioridade é obrigatória")
        Prioridade prioridade,

        @NotNull(message = "O status é obrigatório")
        Status status,

        @NotNull(message = "A categoria é obrigatória")
        Long categoriaId
) {
}
