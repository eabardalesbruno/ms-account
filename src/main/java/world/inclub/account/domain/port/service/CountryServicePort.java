package world.inclub.account.domain.port.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;

public interface CountryServicePort {
    Mono<CountryResponseDto> findById(Long id);
    Flux<CountryResponseDto> findAll();
    Mono<CountryResponseDto> save(CountryRequestDto countryRequestDto);
    Mono<CountryResponseDto> update(Long id, CountryRequestDto countryRequestDto);
    Mono<Void> deleteById(Long id);
}
