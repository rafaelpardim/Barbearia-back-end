package com.barbearia.api.security;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.barbearia.api.entity.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.time.*;
@Service
public class TokenService {
    @Value("${api.security.token.secret}") private String secret;
    public String gerarToken(Usuario usuario) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create().withIssuer("barbearia-api").withSubject(usuario.getEmail())
                .withExpiresAt(LocalDateTime.now().plusHours(8).toInstant(ZoneOffset.of("-03:00"))).sign(algorithm);
    }
    public String validarToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm).withIssuer("barbearia-api").build().verify(token).getSubject();
        } catch (JWTVerificationException e) { return null; }
    }
}
