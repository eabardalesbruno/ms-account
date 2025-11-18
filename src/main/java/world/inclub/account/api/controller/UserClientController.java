package world.inclub.account.api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.dtos.account.UserClientDto;
import world.inclub.account.domain.dtos.request.userclientRequestDto;
import world.inclub.account.domain.entities.UserClient;
import world.inclub.account.domain.mappers.AccountMapperImpl;
import world.inclub.account.domain.mappers.UserClientMapperImpl;
import world.inclub.account.domain.port.service.EmailServicePort;
import world.inclub.account.domain.port.service.UserClientServicePort;
import world.inclub.account.domain.dtos.response.ApiResponseDto;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/v2/user-clients")
public class UserClientController {
    @Autowired
    private UserClientServicePort userClientService;

    @Autowired
    private AccountMapperImpl accountMapper;

    @Autowired
    private UserClientMapperImpl userClientMapper;

    @Autowired
    private EmailServicePort EmailServiceImpl;

    private static final Logger logger = LoggerFactory.getLogger(UserClientController.class);

    private static final ConcurrentHashMap<String, TokenInfo> resetTokens = new ConcurrentHashMap<>();

    private static class TokenInfo {
        Long userclientid;
        String email;
        java.time.LocalDateTime expiresAt;

        TokenInfo(Long userclientid, String email, java.time.LocalDateTime expiresAt) {
            this.userclientid = userclientid;
            this.email = email;
            this.expiresAt = expiresAt;
        }
    }

    @GetMapping
    public Flux<UserClientDto> getAll() {
        return userClientService.findAll()
            .map(accountMapper::toDto)
            .doOnError(e -> logger.error("Error en GET /user-clients", e));
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<UserClientDto> getById(@PathVariable Long id) {
        return userClientService.findById(id)
            .map(accountMapper::toDto)
            .switchIfEmpty(Mono.error(new RuntimeException("No se encontró el registro con id: " + id)))
            .doOnError(e -> logger.error("Error al buscar el usuario con id {}: {}", id, e.getMessage()));
    }

    @PostMapping
    public Mono<UserClient> create(@RequestBody userclientRequestDto dto) {
        dto.setCreatedat(java.time.LocalDateTime.now().toString());
        UserClient userClient = userClientMapper.toEntity(dto);
        userClient.setIsMustChangePassword(true);
        // Forzar el id a null para que R2dbcRepository.save haga un INSERT
        userClient.setId(null);
        return userClientService.save(userClient)
            .doOnError(e -> logger.error("Error al crear usuario: {}", e.getMessage(), e));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ApiResponseDto>> update(@PathVariable Long id, @RequestBody userclientRequestDto dto) {
        dto.setUserclientid(id); // Asigna el id del path al DTO
        UserClient userClient = userClientMapper.toEntity(dto);
        logger.info("[CONTROLLER] PUT /user-clients/{} - Body recibido: {}", id, userClient);
        return userClientService.findById(id)
            .flatMap(existingUser -> {
                userClient.setId(id);
                if (userClient.getCreatedAt() == null) {
                    userClient.setCreatedAt(existingUser.getCreatedAt());
                }
                logger.info("[CONTROLLER] Llamando a userClientService.update con: {}", userClient);
                return userClientService.update(userClient)
                    .map(updated -> {
                        logger.info("[CONTROLLER] Usuario actualizado correctamente: {}", updated);
                        return ResponseEntity.ok(new ApiResponseDto("El registro fue actualizado"));
                    });
            })
            .switchIfEmpty(Mono.just(ResponseEntity.status(404)
                .body(new ApiResponseDto("No se encontró el registro para actualizar"))))
            .onErrorResume(e -> {
                logger.error("[CONTROLLER] Error al actualizar el usuario con id {}: {}", id, e.getMessage(), e);
                return Mono.just(ResponseEntity.status(500)
                    .body(new ApiResponseDto("Error al actualizar el registro: " + e.getMessage())));
            });
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<ApiResponseDto>> deleteById(@PathVariable Long id) {
        return userClientService.findById(id)
            .flatMap(user -> userClientService.deleteById(id)
                .thenReturn(ResponseEntity.ok(new ApiResponseDto("El registro se eliminó con éxito"))))
            .defaultIfEmpty(ResponseEntity.status(404)
                .body(new ApiResponseDto("Ya no se encuentra el registro, fue eliminado o nunca existió.")));
    }

    @PatchMapping("/change-password/{userclientid}")
    public Mono<ResponseEntity<ApiResponseDto>> changePassword(@PathVariable Long userclientid, @RequestBody Map<String, String> body) {
        String token = body.get("token");
        String newPassword = body.get("newPassword");
        if (token == null || token.isEmpty() || newPassword == null || newPassword.isEmpty()) {
            return Mono.just(ResponseEntity.badRequest().body(new ApiResponseDto("Token y nueva contraseña son requeridos")));
        }
        TokenInfo tokenInfo = resetTokens.get(token);
        if (tokenInfo == null || !tokenInfo.userclientid.equals(userclientid)) {
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponseDto("Token inválido o no corresponde al usuario")));
        }
        if (tokenInfo.expiresAt.isBefore(java.time.LocalDateTime.now())) {
            resetTokens.remove(token);
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponseDto("Token expirado")));
        }
        // Token válido, proceder con el cambio de contraseña
        return userClientService.findById(userclientid)
            .flatMap(user -> {
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                user.setPassword(encoder.encode(newPassword));
                user.setIsMustChangePassword(false);
                resetTokens.remove(token);
                return userClientService.save(user)
                    .thenReturn(ResponseEntity.ok(new ApiResponseDto("La contraseña fue cambiada con éxito")));
            })
            .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponseDto("Usuario no encontrado"))))
            .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponseDto("Error interno: " + e.getMessage()))));
    }

    @PostMapping("/request-password-reset/{userclientid}")
    public Mono<ResponseEntity<ApiResponseDto>> requestPasswordReset(@PathVariable Long userclientid, @RequestBody Map<String, String> body) {
        String email = body.get("email");
        if (email == null || email.isEmpty()) {
            return Mono.just(ResponseEntity.badRequest().body(new ApiResponseDto("Email requerido")));
        }
        return userClientService.findById(userclientid)
            .filter(user -> email.equals(user.getEmail()))
            .flatMap(user -> {
                String token = java.util.UUID.randomUUID().toString();
                java.time.LocalDateTime expiresAt = java.time.LocalDateTime.now().plusMinutes(1);
                resetTokens.put(token, new TokenInfo(userclientid, email, expiresAt));
                EmailServiceImpl.sendPasswordResetEmail(email, token);
                logger.info("Token de reseteo generado y enviado para userclientid {} email {}: {} (expira en: {})", userclientid, email, token, expiresAt);
                return Mono.just(ResponseEntity.ok(new ApiResponseDto("Se ha enviado un correo con el enlace para cambiar la contraseña")));
            })
            .switchIfEmpty(Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponseDto("Usuario no encontrado para ese email y userclientid"))))
            .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponseDto("Error interno: " + e.getMessage()))));
    }
}
