package com.vitor.tecnico.aparelho.service;

import com.vitor.tecnico.aparelho.dto.AparelhoRequestDTO;
import com.vitor.tecnico.aparelho.dto.AparelhoResponseDTO;
import com.vitor.tecnico.aparelho.entity.Aparelho;
import com.vitor.tecnico.aparelho.repository.AparelhoRepository;
import com.vitor.tecnico.cliente.entity.Cliente;
import com.vitor.tecnico.cliente.repository.ClienteRepository;
import com.vitor.tecnico.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AparelhoService {

    private final AparelhoRepository aparelhoRepository;
    private final ClienteRepository clienteRepository;

    public AparelhoService(
            AparelhoRepository aparelhoRepository,
            ClienteRepository clienteRepository) {
        this.aparelhoRepository = aparelhoRepository;
        this.clienteRepository = clienteRepository;
    }

    public AparelhoResponseDTO cadastrar(AparelhoRequestDTO dto) {

        Cliente cliente = buscarCliente(dto.getClienteId());

        Aparelho aparelho = new Aparelho();

        aparelho.setTipo(dto.getTipo());
        aparelho.setMarca(dto.getMarca());
        aparelho.setModelo(dto.getModelo());
        aparelho.setNumeroSerie(dto.getNumeroSerie());
        aparelho.setDescricao(dto.getDescricao());
        aparelho.setCliente(cliente);

        Aparelho aparelhoSalvo = aparelhoRepository.save(aparelho);

        return converterParaResponseDTO(aparelhoSalvo);
    }

    private AparelhoResponseDTO converterParaResponseDTO(Aparelho aparelho) {

        return AparelhoResponseDTO.builder()
                .id(aparelho.getId())
                .tipo(aparelho.getTipo())
                .marca(aparelho.getMarca())
                .modelo(aparelho.getModelo())
                .numeroSerie(aparelho.getNumeroSerie())
                .descricao(aparelho.getDescricao())
                .clienteId(aparelho.getCliente().getId())
                .nomeCliente(aparelho.getCliente().getNome())
                .build();
    }

    public List<AparelhoResponseDTO> listarTodos() {

        return aparelhoRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public AparelhoResponseDTO buscarPorId(Long id) {

        Aparelho aparelho = aparelhoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aparelho não encontrado com ID: " + id
                ));

        return converterParaResponseDTO(aparelho);
    }

    public AparelhoResponseDTO atualizar(
            Long id,
            AparelhoRequestDTO dto) {

        Aparelho aparelho = aparelhoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aparelho não encontrado com ID: " + id
                ));

        Cliente cliente = buscarCliente(dto.getClienteId());

        aparelho.setTipo(dto.getTipo());
        aparelho.setMarca(dto.getMarca());
        aparelho.setModelo(dto.getModelo());
        aparelho.setNumeroSerie(dto.getNumeroSerie());
        aparelho.setDescricao(dto.getDescricao());
        aparelho.setCliente(cliente);

        Aparelho aparelhoAtualizado = aparelhoRepository.save(aparelho);

        return converterParaResponseDTO(aparelhoAtualizado);
    }

    public void deletar(Long id) {

        Aparelho aparelho = aparelhoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aparelho não encontrado com ID: " + id
                ));

        aparelhoRepository.delete(aparelho);
    }

    private Cliente buscarCliente(Long clienteId) {

        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado com ID: " + clienteId
                ));
    }


    public List<AparelhoResponseDTO> listarPorCliente(Long clienteId) {

        buscarCliente(clienteId);

        List<Aparelho> aparelhos =
                aparelhoRepository.findByClienteId(clienteId);

        return aparelhos.stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

}
