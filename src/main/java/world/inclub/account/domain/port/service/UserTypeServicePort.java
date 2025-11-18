package world.inclub.account.domain.port.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserType;

public interface UserTypeServicePort {
    Flux<UserType> findAll();

    Mono<UserType> findByUserid(Long userid);

    Mono<UserType> save(UserType userType);

    Mono<UserType> update(UserType userType);

    Mono<Void> deleteByUserid(Long userid);
}
