package com.vitor.tecnico.cliente.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ClienteRequestDTO {
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
    private String nome;

    @Size(min = 11, max = 11, message = "O CPF deve conter 11 números")
    private String cpf;

    @NotBlank(message = "O telefone é obrigatório")
    @Size(max = 20)
    private String telefone;

    @Email(message = "E-mail inválido")
    private String email;

    @Size(max = 255)
    private String endereco;
}
