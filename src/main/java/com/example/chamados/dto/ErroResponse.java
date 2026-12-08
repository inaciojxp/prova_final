package com.example.chamados.dto;

import java.util.List;

public record ErroResponse(int status, String mensagem, List<String> erros) {
}
