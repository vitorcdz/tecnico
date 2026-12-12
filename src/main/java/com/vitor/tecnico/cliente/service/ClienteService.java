package com.vitor.tecnico.cliente.service;

import com.vitor.tecnico.cliente.dto.ClienteRequestDTO;
import com.vitor.tecnico.cliente.dto.ClienteResponseDTO;
import com.vitor.tecnico.cliente.entity.Cliente;
import com.vitor.tecnico.cliente.repository.ClienteRepository;

import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponseDTO cadastrar(ClienteRequestDTO dto) {

        Cliente cliente = new Cliente();

        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEmail(dto.getEmail());
        cliente.setEndereco(dto.getEndereco());

        Cliente clienteSalvo = clienteRepository.save(cliente);

        return converterParaResponseDTO(clienteSalvo);
    }

    private ClienteResponseDTO converterParaResponseDTO(Cliente cliente) {

        return ClienteResponseDTO.builder()
                .id(cliente.getId())
                .nome(cliente.getNome())
                .cpf(cliente.getCpf())
                .telefone(cliente.getTelefone())
                .email(cliente.getEmail())
                .endereco(cliente.getEndereco())
                .dataCadastro(cliente.getDataCadastro())
                .build();
    }
}