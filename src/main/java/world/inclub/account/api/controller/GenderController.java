package world.inclub.account.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.Gender;
import world.inclub.account.domain.port.service.GenderServicePort;

@RestController
@RequestMapping("/api/v2/genders")
public class GenderController {
    @Autowired
    private GenderServicePort genderService;

    @GetMapping
    public Flux<Gender> getAll() {
        return genderService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Gender> getById(@PathVariable Long id) {
        return genderService.findById(id);
    }

    @PostMapping
    public Mono<Gender> create(@RequestBody Gender gender) {
        return genderService.save(gender);
    }

    @PutMapping
    public Mono<Gender> update(@RequestBody Gender gender) {
        return genderService.update(gender);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return genderService.deleteById(id);
    }
}
