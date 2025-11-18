package world.inclub.account.api.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.DocumentType;
import world.inclub.account.domain.port.repository.DocumentTypeRepositoryPort;
import world.inclub.account.domain.port.service.DocumentTypeServicePort;

@Service
@RequiredArgsConstructor
@Log4j2
public class DocumentTypeServiceImpl implements DocumentTypeServicePort {
    private final DocumentTypeRepositoryPort documentTypeRepository;

    @Override
    public Flux<DocumentType> findAll() {
        return documentTypeRepository.findAll().onErrorResume(error -> {
            log.error("Error fetching document types: " + error.getMessage(), error);
            return Flux.empty();
        });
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
    public Mono<DocumentType> update(DocumentType documentType) {
        return documentTypeRepository.save(documentType);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return documentTypeRepository.deleteById(id);
    }
}
