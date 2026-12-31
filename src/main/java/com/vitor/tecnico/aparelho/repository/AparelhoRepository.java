package com.vitor.tecnico.aparelho.repository;

import com.vitor.tecnico.aparelho.entity.Aparelho;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AparelhoRepository extends JpaRepository<Aparelho, Long> {

    List<Aparelho> findByClienteId(Long clienteId);
}
