package world.inclub.account.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.DocumentType;
import world.inclub.account.domain.port.service.DocumentTypeServicePort;

@RestController
@RequestMapping("/api/v2/document-types")
public class DocumentTypeController {
    @Autowired
    private DocumentTypeServicePort documentTypeService;

    @GetMapping
    public Flux<DocumentType> getAll() {
        return documentTypeService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<DocumentType> getById(@PathVariable Long id) {
        return documentTypeService.findById(id);
    }

    @PostMapping
    public Mono<DocumentType> create(@RequestBody DocumentType documentType) {
        return documentTypeService.save(documentType);
    }

    @PutMapping
    public Mono<DocumentType> update(@RequestBody DocumentType documentType) {
        return documentTypeService.update(documentType);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return documentTypeService.deleteById(id);
    }
}
