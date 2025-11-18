package world.inclub.account.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserType;
import world.inclub.account.domain.port.repository.UserTypeRepositoryPort;
import world.inclub.account.domain.port.service.UserTypeServicePort;

@Service
@RequiredArgsConstructor
public class UserTypeServiceImpl implements UserTypeServicePort {
    private final UserTypeRepositoryPort userTypeRepository;

    @Override
    public Flux<UserType> findAll() {
        return userTypeRepository.findAll();
    }

    @Override
    public Mono<UserType> findByUserid(Long userid) {
        return userTypeRepository.findByUserid(userid);
    }

    @Override
    public Mono<UserType> save(UserType userType) {
        return userTypeRepository.save(userType);
    }

    @Override
    public Mono<UserType> update(UserType userType) {
        return userTypeRepository.save(userType);
    }

    @Override
    public Mono<Void> deleteByUserid(Long userid) {
        return userTypeRepository.deleteByUserid(userid);
    }
}
