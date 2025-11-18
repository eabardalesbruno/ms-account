package world.inclub.account.infraestructure.postgres.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import world.inclub.account.domain.entities.DocumentType;

public interface IDocumentTypeRepository extends R2dbcRepository<DocumentType, Long> {
}
