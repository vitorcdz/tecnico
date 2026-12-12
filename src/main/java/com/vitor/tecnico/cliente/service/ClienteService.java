package com.vitor.tecnico.cliente.service;

import com.vitor.tecnico.cliente.dto.ClienteRequestDTO;
import com.vitor.tecnico.cliente.dto.ClienteResponseDTO;
import com.vitor.tecnico.cliente.entity.Cliente;
import com.vitor.tecnico.cliente.repository.ClienteRepository;

import com.vitor.tecnico.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<ClienteResponseDTO> listarTodos() {

        return clienteRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public ClienteResponseDTO buscarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado com ID: " + id
                ));

        return converterParaResponseDTO(cliente);
    }

    public ClienteResponseDTO atualizar(
            Long id,
            ClienteRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado com ID: " + id
                ));

        cliente.setNome(dto.getNome());
        cliente.setCpf(dto.getCpf());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEmail(dto.getEmail());
        cliente.setEndereco(dto.getEndereco());

        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return converterParaResponseDTO(clienteAtualizado);
    }

    public void deletar(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado com ID: " + id
                ));

        clienteRepository.delete(cliente);
    }
}