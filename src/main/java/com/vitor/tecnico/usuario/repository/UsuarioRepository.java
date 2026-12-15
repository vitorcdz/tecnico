package com.vitor.tecnico.usuario.repository;

import com.vitor.tecnico.usuario.entity.PerfilUsuario;
import com.vitor.tecnico.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByPerfil(PerfilUsuario perfil);
}
