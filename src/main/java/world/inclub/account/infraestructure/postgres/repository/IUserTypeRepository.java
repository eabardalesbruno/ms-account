package world.inclub.account.infraestructure.postgres.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import world.inclub.account.domain.entities.UserType;

public interface IUserTypeRepository extends ReactiveCrudRepository<UserType, Long> {
}
