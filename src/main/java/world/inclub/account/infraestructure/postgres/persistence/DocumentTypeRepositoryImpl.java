package world.inclub.account.infraestructure.postgres.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.DocumentType;
import world.inclub.account.domain.port.repository.DocumentTypeRepositoryPort;
import world.inclub.account.infraestructure.postgres.repository.IDocumentTypeRepository;

@Repository
@RequiredArgsConstructor
public class DocumentTypeRepositoryImpl implements DocumentTypeRepositoryPort {
    private final IDocumentTypeRepository documentTypeRepository;

    @Override
    public Flux<DocumentType> findAll() {
        return documentTypeRepository.findAll();
    }

    @Override
    public Mono<DocumentType> findById(Long id) {
        return documentTypeRepository.findById(id);
    }

    @Override
    public Mono<DocumentType> save(DocumentType documentType) {
        return documentTypeRepository.save(documentType);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return documentTypeRepository.deleteById(id);
    }
}
