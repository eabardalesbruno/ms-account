package world.inclub.account.domain.port.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserClient;

public interface UserClientRepositoryPort {
    Mono<UserClient> findById(Long userclientid);
    Flux<UserClient> findAll();
    Mono<UserClient> findByEmail(String email);
    Mono<UserClient> findByUsername(String username);
    Flux<UserClient> findByIsUserInClub(Boolean isuserinclub);
    Mono<UserClient> save(UserClient userClient);
    Mono<UserClient> update(UserClient userClient);
    Mono<Void> deleteById(Long userclientid);
}

