package com.vitor.tecnico.aparelho.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AparelhoRequestDTO {

    private String tipo;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private String descricao;
    private Long clienteId;
}