package world.inclub.account.api.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserClient;
import world.inclub.account.domain.port.repository.UserClientRepositoryPort;
import world.inclub.account.domain.port.service.UserClientServicePort;

@Service
@RequiredArgsConstructor
public class UserClientServiceImpl implements UserClientServicePort {
    private final UserClientRepositoryPort userClientRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserClientServiceImpl.class);

    @Override
    public Mono<UserClient> findById(Long userclientid) {
        return userClientRepository.findById(userclientid)
            .switchIfEmpty(Mono.empty());
    }

    @Override
    public Flux<UserClient> findAll() {
        return userClientRepository.findAll();
    }

    @Override
    public Mono<UserClient> findByEmail(String email) {
        return userClientRepository.findByEmail(email);
    }

    @Override
    public Mono<UserClient> findByUsername(String username) {
        return userClientRepository.findByUsername(username);
    }

    @Override
    public Flux<UserClient> findByIsUserInClub(Boolean isuserinclub) {
        return userClientRepository.findByIsUserInClub(isuserinclub);
    }

    @Override
    public Mono<UserClient> save(UserClient userClient) {
        return userClientRepository.save(userClient);
    }

    @Override
    public Mono<UserClient> update(UserClient userClient) {
        logger.info("[SERVICE] Actualizando usuario: {}", userClient);
        // Obtener el usuario actual de la base de datos
        return userClientRepository.findById(userClient.getId())
            .flatMap(existingUser -> {
                // Mantener el password actual, nunca sobrescribirlo
                userClient.setPassword(existingUser.getPassword());
                return userClientRepository.update(userClient)
                    .doOnSuccess(updated -> logger.info("[SERVICE] Usuario actualizado correctamente: {}", updated))
                    .doOnError(e -> logger.error("[SERVICE] Error al actualizar usuario: {}", e.getMessage(), e));
            });
    }

    @Override
    public Mono<Void> deleteById(Long userclientid) {
        return userClientRepository.deleteById(userclientid);
    }
}
