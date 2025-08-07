package br.com.gustavohenrique.gestao_cursos.auth.useCases;

import br.com.gustavohenrique.gestao_cursos.auth.dto.CreateAthResponse;
import br.com.gustavohenrique.gestao_cursos.auth.dto.CreateAuthRequest;
import br.com.gustavohenrique.gestao_cursos.modules.users.UserRepository;
import br.com.gustavohenrique.gestao_cursos.modules.users.entities.RoleUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Service
public class CreateAuthUseCase {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CreateAthResponse execute (CreateAuthRequest createAuthRequest, RoleUser roleUser) {
        var user = this.userRepository.findByEmail(createAuthRequest.getEmail());

        if (user.isEmpty()) {
            throw new UsernameNotFoundException("Email ou senha incorretos");
        }

        var passwordMatches = this.passwordEncoder
                .matches(createAuthRequest.getPassword(), user.get().getPassword());

        if (!passwordMatches) {
            throw new UsernameNotFoundException("Email ou senha incorretos");
        }

        if (!user.get().getRole().equals(roleUser)) {
            throw new UsernameNotFoundException("Email ou senha incorretos");
        }

        var issuedAt = Instant.now();
        var expiresIn = issuedAt.plus(Duration.ofMinutes(30));

        SecretKey key = Keys.hmacShaKeyFor("secret@3918FORTEsecret@3918FORTE".getBytes());

        Map<String, String> claims = new HashMap<>();
        claims.put("roles", roleUser.toString());

        String token = Jwts.builder()
                .subject(user.get().getId().toString())
                .issuer("gestao_cursos")
                .issuedAt(Date.from(issuedAt))
                .expiration(Date.from(expiresIn))
                .claims(claims)
                .signWith(key)
                .compact();

        return CreateAthResponse.builder()
                .acess_token(token)
                .created_at(Date.from(issuedAt))
                .exprires_in(Date.from(expiresIn))
                .build();
    }
}
