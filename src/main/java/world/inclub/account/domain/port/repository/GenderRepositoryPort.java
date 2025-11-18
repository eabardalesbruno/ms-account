package world.inclub.account.domain.port.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Gender;

public interface GenderRepositoryPort {
    Flux<Gender> findAll();
    Mono<Gender> findById(Long genderid);
    Mono<Gender> save(Gender gender);
    Mono<Void> deleteById(Long genderid);
}
