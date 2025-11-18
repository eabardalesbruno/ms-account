package world.inclub.account.infraestructure.postgres.persistence;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Gender;
import world.inclub.account.domain.port.repository.GenderRepositoryPort;
import world.inclub.account.infraestructure.postgres.repository.IGenderRepository;

@Repository
@RequiredArgsConstructor
@Log4j2
public class GenderRepositoryImpl implements GenderRepositoryPort {
    private final IGenderRepository genderRepository;

    @Override
    public Flux<Gender> findAll() {
        return genderRepository.findAll();
    }

    @Override
    public Mono<Gender> findById(Long id) {
        return genderRepository.findById(id);
    }

    @Override
    public Mono<Gender> save(Gender gender) {
        return genderRepository.save(gender);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return genderRepository.deleteById(id);
    }
}
