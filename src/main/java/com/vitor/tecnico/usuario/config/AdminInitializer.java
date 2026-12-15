package com.vitor.tecnico.usuario.config;

import com.vitor.tecnico.usuario.entity.PerfilUsuario;
import com.vitor.tecnico.usuario.entity.Usuario;
import com.vitor.tecnico.usuario.repository.UsuarioRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final Environment environment;

    public AdminInitializer(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            Environment environment) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {

        if (usuarioRepository.existsByPerfil(PerfilUsuario.ADMIN)) {
            System.out.println("Administrador já cadastrado.");
            return;
        }

        String nome = environment.getProperty("ADMIN_NOME");
        String email = environment.getProperty("ADMIN_EMAIL");
        String senha = environment.getProperty("ADMIN_SENHA");

        if (nome == null || email == null || senha == null
                || nome.isBlank() || email.isBlank() || senha.isBlank()) {
            System.out.println("Variáveis do administrador não configuradas.");
            return;
        }

        if (senha.length() < 12) {
            throw new IllegalStateException(
                    "A senha inicial do administrador deve ter pelo menos 12 caracteres."
            );
        }

        Usuario admin = new Usuario();

        admin.setNome(nome);
        admin.setEmail(email);
        admin.setSenha(passwordEncoder.encode(senha));
        admin.setPerfil(PerfilUsuario.ADMIN);

        usuarioRepository.save(admin);

        System.out.println("Administrador inicial criado com sucesso!");
    }
}
