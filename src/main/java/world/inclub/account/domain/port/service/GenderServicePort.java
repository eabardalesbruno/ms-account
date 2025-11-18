package world.inclub.account.domain.port.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Gender;

public interface GenderServicePort {
    Flux<Gender> findAll();

    Mono<Gender> findById(Long id);

    Mono<Gender> save(Gender gender);

    Mono<Gender> update(Gender gender);

    Mono<Void> deleteById(Long id);
}
