package com.example.comunicacao_api.services;

import com.example.comunicacao_api.dto.AgendamentoRequestDTO;
import com.example.comunicacao_api.dto.AgendamentoResponseDTO;
import com.example.comunicacao_api.enums.StatusAgendamento;
import com.example.comunicacao_api.model.Agendamento;
import com.example.comunicacao_api.repository.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO agendamentoRequestDTO){
        Agendamento agendamento = Agendamento.builder().
                destinatario(agendamentoRequestDTO.destinatario())
                .mensagem(agendamentoRequestDTO.mensagem())
                .tipoComunicacao(agendamentoRequestDTO.tipoComunicacao())
                .dataHoraEnvio(agendamentoRequestDTO.dataHoraEnvio())
                .status(StatusAgendamento.AGENDADO)
                .criadoEm(LocalDateTime.now())
                .build();
        return toResponse(agendamentoRepository.save(agendamento));
    }

    public AgendamentoResponseDTO buscarPorId(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado"));
        return toResponse(agendamento);
    }

    public void remover(Long id){
        if (!agendamentoRepository.existsById(id)){
            throw new EntityNotFoundException("Agendamento não encontrado!");
        }
        agendamentoRepository.deleteById(id);
    }

    public AgendamentoResponseDTO toResponse(Agendamento agendamento) {
        return new AgendamentoResponseDTO(
                agendamento.getId(),
                agendamento.getDestinatario(),
                agendamento.getMensagem(),
                agendamento.getTipoComunicacao(),
                agendamento.getDataHoraEnvio(),
                agendamento.getStatus(),
                agendamento.getCriadoEm()
        );
    }

}
