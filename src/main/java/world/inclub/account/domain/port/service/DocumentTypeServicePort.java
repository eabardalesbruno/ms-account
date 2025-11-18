package world.inclub.account.domain.port.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.DocumentType;

public interface DocumentTypeServicePort {
    Flux<DocumentType> findAll();

    Mono<DocumentType> findById(Long id);

    Mono<DocumentType> save(DocumentType documentType);

    Mono<DocumentType> update(DocumentType documentType);

    Mono<Void> deleteById(Long id);
}
