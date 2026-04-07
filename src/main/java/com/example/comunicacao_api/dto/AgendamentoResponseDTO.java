package com.example.comunicacao_api.dto;

import com.example.comunicacao_api.enums.StatusAgendamento;
import com.example.comunicacao_api.enums.TipoComunicacao;

import java.time.LocalDateTime;

public record AgendamentoResponseDTO(
        Long id,
        String destinatorio,
        String mensagem,
        TipoComunicacao tipoComunicacao,
        LocalDateTime dataHoraEnvio,
        StatusAgendamento status,
        LocalDateTime criadoEm
) {

}
