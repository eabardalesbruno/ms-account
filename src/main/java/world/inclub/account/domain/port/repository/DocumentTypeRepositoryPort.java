package world.inclub.account.domain.port.repository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.DocumentType;

public interface DocumentTypeRepositoryPort {
    Flux<DocumentType> findAll();
    Mono<DocumentType> findById(Long id);
    Mono<DocumentType> save(DocumentType documentType);
    Mono<Void> deleteById(Long id);
}
