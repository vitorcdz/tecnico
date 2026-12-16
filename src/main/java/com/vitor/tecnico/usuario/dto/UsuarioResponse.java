package com.vitor.tecnico.usuario.dto;

import com.vitor.tecnico.usuario.entity.PerfilUsuario;

public record UsuarioResponse(
        String nome,
        String email,
        PerfilUsuario perfil
        )
    {
}