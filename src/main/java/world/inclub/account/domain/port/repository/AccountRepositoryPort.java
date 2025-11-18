package world.inclub.account.domain.port.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.model.UserClient;

public interface AccountRepositoryPort {
    Mono<UserClient> findById(Long userClientId);
    Flux<UserClient> findAll();
    Mono<UserClient> save(UserClient userClient);
    Mono<UserClient> update(UserClient userClient);
    Mono<Void> deleteById(Long userClientId);
}

