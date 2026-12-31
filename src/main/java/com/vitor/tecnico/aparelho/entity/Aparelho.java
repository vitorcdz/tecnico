package com.vitor.tecnico.aparelho.entity;

import com.vitor.tecnico.cliente.entity.Cliente;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aparelhos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Aparelho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String tipo;

    @Column(length = 100)
    private String marca;

    @Column(length = 100)
    private String modelo;

    @Column(length = 100)
    private String numeroSerie;

    @Column(length = 500)
    private String descricao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
}
