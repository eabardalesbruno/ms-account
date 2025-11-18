package world.inclub.account.api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Gender;
import world.inclub.account.domain.port.repository.GenderRepositoryPort;
import world.inclub.account.domain.port.service.GenderServicePort;

@Service
@RequiredArgsConstructor
@Log4j2
public class GenderServiceImpl implements GenderServicePort {
    private final GenderRepositoryPort genderRepository;

    @Override
    public Flux<Gender> findAll() {
        return genderRepository.findAll();
    }

    @Override
    public Mono<Gender> findById(Long id) {
        return genderRepository.findById(id).onErrorResume(e -> {
            log.error("Error fetching gender by ID: " + e.getMessage(), e);
            return Mono.empty();
        });
    }

    @Override
    public Mono<Gender> save(Gender gender) {
        return genderRepository.save(gender);
    }

    @Override
    public Mono<Gender> update(Gender gender) {
        return genderRepository.save(gender);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return genderRepository.deleteById(id);
    }
}
