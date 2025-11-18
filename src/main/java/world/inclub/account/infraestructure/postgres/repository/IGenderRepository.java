package world.inclub.account.infraestructure.postgres.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import world.inclub.account.domain.entities.Gender;

public interface IGenderRepository extends R2dbcRepository<Gender, Long> {
    Flux<Gender> findAll();
}

