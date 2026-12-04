package br.edu.ucsal.ms_professor.config;

import br.edu.ucsal.ms_professor.entity.Usuario;
import br.edu.ucsal.ms_professor.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserSeeder implements CommandLineRunner {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final String adminEmail;
    private final String adminPassword;

    public AdminUserSeeder(UsuarioRepository repository, PasswordEncoder passwordEncoder,
                           @Value("${ADMIN_EMAIL:}") String adminEmail,
                           @Value("${ADMIN_PASSWORD:}") String adminPassword) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.adminEmail = adminEmail;
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(String... args) {
        if (adminEmail.isEmpty() && adminPassword.isEmpty()) {
            return;
        }
        if (adminEmail.isBlank() || adminPassword.isBlank()) {
            throw new IllegalStateException("Configure ADMIN_EMAIL e ADMIN_PASSWORD juntos.");
        }

        Usuario usuario = repository.findByEmailIgnoreCase(adminEmail)
                .orElseGet(Usuario::new);
        usuario.setEmail(adminEmail);
        usuario.setSenhaHash(passwordEncoder.encode(adminPassword));
        usuario.setRole("ADMIN");
        usuario.setAtivo(true);
        repository.save(usuario);
    }
}
