package com.vitor.tecnico.aparelho.controller;

import com.vitor.tecnico.aparelho.dto.AparelhoRequestDTO;
import com.vitor.tecnico.aparelho.dto.AparelhoResponseDTO;
import com.vitor.tecnico.aparelho.service.AparelhoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aparelhos")
public class AparelhoController {

    private final AparelhoService aparelhoService;

    public AparelhoController(AparelhoService aparelhoService) {
        this.aparelhoService = aparelhoService;
    }

    @PostMapping
    public ResponseEntity<AparelhoResponseDTO> cadastrar(
            @RequestBody AparelhoRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(aparelhoService.cadastrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<AparelhoResponseDTO>> listarTodos() {

        return ResponseEntity.ok(aparelhoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AparelhoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(aparelhoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AparelhoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody AparelhoRequestDTO dto) {

        return ResponseEntity.ok(aparelhoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        aparelhoService.deletar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<AparelhoResponseDTO>> listarPorCliente(
            @PathVariable Long clienteId) {

        return ResponseEntity.ok(
                aparelhoService.listarPorCliente(clienteId)
        );
    }
}