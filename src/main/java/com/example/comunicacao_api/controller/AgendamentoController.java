package com.example.comunicacao_api.controller;

import com.example.comunicacao_api.dto.AgendamentoRequestDTO;
import com.example.comunicacao_api.dto.AgendamentoResponseDTO;
import com.example.comunicacao_api.model.Agendamento;
import com.example.comunicacao_api.services.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/agendamento")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService service;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> agendar(AgendamentoRequestDTO requestDTO){
        AgendamentoResponseDTO responseDTO = service.agendar(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponseDTO> buscarPorId(Long id) {
        AgendamentoResponseDTO responseDTO = service.buscarPorId(id);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
