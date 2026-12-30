package com.devluiz.orderservice.security;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

public record CurrentUser(Long id, boolean admin) {

    public static CurrentUser from(Jwt jwt) {
        // O id do usuário está no "sub" (subject), o campo padrão do JWT para dizer DE QUEM é o token.
        // Ele chega como texto ("1"), então é convertido para Long.
        Long userId;
        try {
            userId = Long.valueOf(jwt.getSubject());
        } catch (NumberFormatException e) {
            //Ex: Um token antigo, emitido antes desta mudança, com o email no "sub": 401
            throw new BadCredentialsException("Token com identificador de usuário inválido.");
        }
        List<String> roles = jwt.getClaimAsStringList("roles");
        boolean admin = roles != null && roles.contains("ROLE_ADMIN");
        return new CurrentUser(userId, admin);
    }
}
