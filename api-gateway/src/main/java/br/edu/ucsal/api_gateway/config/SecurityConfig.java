package br.edu.ucsal.api_gateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(authorize -> authorize


                        //Rotas públicas.

                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/actuator/health", "/actuator/info").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()


                         //Rotas administrativas do professores-service.

                        .requestMatchers("/api/escolas/**").hasRole("ADMIN")
                        .requestMatchers("/api/professores/**").hasRole("ADMIN")
                        .requestMatchers("/api/horarios/**").hasRole("ADMIN")
                        .requestMatchers("/api/relatorios/**").hasRole("ADMIN")

                        /*
                         * Rotas de disciplinas no ms-academico.
                         * ADMIN e PROFESSOR podem consultar.
                         * Apenas ADMIN pode cadastrar, alterar, inativar ou remover.
                         */
                        .requestMatchers(HttpMethod.GET, "/aca/disciplinas/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers(HttpMethod.POST, "/aca/disciplinas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/aca/disciplinas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/aca/disciplinas/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/aca/disciplinas/**").hasRole("ADMIN")


                         //Rotas do professor
                        .requestMatchers("/api/disponibilidades", "/api/disponibilidades/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers("/api/interesses/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers("/api/formacoes/**").hasAnyRole("ADMIN", "PROFESSOR")
                        .requestMatchers("/api/me/**").hasAnyRole("ADMIN", "PROFESSOR")


                        //Qualquer outra rota precisa de autenticação.

                        .anyRequest().authenticated()
                )

                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(jwtAuthenticationConverter())
                        )
                )

                .build();
    }

    @Bean
    public JwtDecoder jwtDecoder(@Value("${app.jwt.secret}") String jwtSecret) {
        SecretKeySpec secretKey = new SecretKeySpec(
                jwtSecret.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256"
        );

        return NimbusJwtDecoder
                .withSecretKey(secretKey)
                .build();
    }

    private Converter<Jwt, AbstractAuthenticationToken> jwtAuthenticationConverter() {
        return jwt -> {
            Collection<GrantedAuthority> authorities = extractAuthorities(jwt);
            return new JwtAuthenticationToken(jwt, authorities, jwt.getSubject());
        };
    }

    private Collection<GrantedAuthority> extractAuthorities(Jwt jwt) {
        Set<String> roles = new LinkedHashSet<>();

        Object roleClaim = jwt.getClaims().get("role");
        Object rolesClaim = jwt.getClaims().get("roles");
        Object authoritiesClaim = jwt.getClaims().get("authorities");

        addRolesFromClaim(roles, roleClaim);
        addRolesFromClaim(roles, rolesClaim);
        addRolesFromClaim(roles, authoritiesClaim);

        return roles.stream()
                .filter(role -> role != null && !role.isBlank())
                .map(String::trim)
                .map(String::toUpperCase)
                .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());
    }

    private void addRolesFromClaim(Set<String> roles, Object claim) {
        if (claim == null) {
            return;
        }

        if (claim instanceof String roleText) {
            String[] separatedRoles = roleText.split(",");

            for (String role : separatedRoles) {
                roles.add(role.trim());
            }

            return;
        }

        if (claim instanceof Collection<?> roleCollection) {
            for (Object role : roleCollection) {
                if (role != null) {
                    roles.add(role.toString().trim());
                }
            }
        }
    }
}