package br.edu.ucsal.ms_professor.controller;

import br.edu.ucsal.ms_professor.dto.AuthResponseDTO;
import br.edu.ucsal.ms_professor.dto.LoginRequestDTO;
import br.edu.ucsal.ms_professor.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@Valid @RequestBody LoginRequestDTO request) {
        return service.login(request);
    }

    @GetMapping("/me")
    public AuthResponseDTO me(JwtAuthenticationToken authentication) {
        Jwt jwt = authentication.getToken();
        Number userId = jwt.getClaim("userId");

        return new AuthResponseDTO(
                userId == null ? null : userId.longValue(),
                jwt.getSubject(),
                jwt.getClaimAsString("role"),
                null
        );
    }
}
