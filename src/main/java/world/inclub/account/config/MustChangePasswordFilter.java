package world.inclub.account.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class MustChangePasswordFilter implements WebFilter {
    private static final Logger logger = LoggerFactory.getLogger(MustChangePasswordFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
        logger.info("Authorization header recibido: {}", authHeader);
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            logger.warn("Token no presente o formato incorrecto");
            return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token requerido"));
        }
        String token = authHeader.substring(7).trim();
        if (token.isEmpty()) {
            logger.warn("Token vacío");
            return Mono.error(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token vacío"));
        }
        return chain.filter(exchange);
    }
}
