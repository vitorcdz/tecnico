package com.vitor.tecnico.aparelho.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AparelhoResponseDTO {

    private Long id;
    private String tipo;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private String descricao;
    private Long clienteId;
    private String nomeCliente;
}
