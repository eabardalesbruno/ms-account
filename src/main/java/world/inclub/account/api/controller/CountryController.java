package world.inclub.account.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.port.service.CountryServicePort;

@RestController
@RequestMapping("/api/v2/countries")
@RequiredArgsConstructor
public class CountryController {
    private final CountryServicePort CountryServicePort;

    @GetMapping
    public Flux<CountryResponseDto> getAllCountries() {
        return CountryServicePort.findAll();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<CountryResponseDto>> getCountryById(@PathVariable Long id) {
        return CountryServicePort.findById(id)
            .map(ResponseEntity::ok)
            .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
