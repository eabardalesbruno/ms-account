package world.inclub.account.domain.port.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Country;

public interface CountryRepositoryPort {
    Flux<Country> findAll();
    Mono<Country> findById(Long idcountry);
    Mono<Country> save(Country country);
    Mono<Void> deleteById(Long idcountry);
}
