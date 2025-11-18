package world.inclub.account.infraestructure.postgres.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserType;
import world.inclub.account.domain.port.repository.UserTypeRepositoryPort;
import world.inclub.account.infraestructure.postgres.repository.IUserTypeRepository;

@Repository
@RequiredArgsConstructor
public class UserTypeRepositoryImpl implements UserTypeRepositoryPort {
    private final IUserTypeRepository userTypeRepository;

    @Override
    public Flux<UserType> findAll() {
        return userTypeRepository.findAll();
    }

    @Override
    public Mono<UserType> findByUserid(Long userid) {
        return userTypeRepository.findById(userid);
    }

    @Override
    public Mono<UserType> save(UserType userType) {
        return userTypeRepository.save(userType);
    }

    @Override
    public Mono<Void> deleteByUserid(Long userid) {
        return userTypeRepository.deleteById(userid);
    }
}
