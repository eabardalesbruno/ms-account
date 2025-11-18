package world.inclub.account.infraestructure.postgres.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import world.inclub.account.domain.entities.Country;

@Repository
public interface ICountryRepository extends ReactiveCrudRepository<Country, Long> {
    Flux<Country> findAll();
}
