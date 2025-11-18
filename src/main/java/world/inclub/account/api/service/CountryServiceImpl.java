package world.inclub.account.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.entities.Country;
import world.inclub.account.domain.mappers.AccountMapperImpl;
import world.inclub.account.domain.port.service.CountryServicePort;
import world.inclub.account.infraestructure.postgres.repository.ICountryRepository;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryServicePort {
    private final ICountryRepository ICountryRepository;
    private final AccountMapperImpl accountMapper;

    @Override
    public Mono<CountryResponseDto> findById(Long id) {
        return ICountryRepository.findById(id)
            .map(accountMapper::toCountryResponseDto);
    }

    @Override
    public Flux<CountryResponseDto> findAll() {
        return ICountryRepository.findAll()
            .map(accountMapper::toCountryResponseDto);
    }

    @Override
    public Mono<CountryResponseDto> save(CountryRequestDto countryRequestDto) {
        Country country = accountMapper.toCountryEntity(countryRequestDto);
        return ICountryRepository.save(country)
            .map(accountMapper::toCountryResponseDto);
    }

    @Override
    public Mono<CountryResponseDto> update(Long id, CountryRequestDto countryRequestDto) {
        Country country = accountMapper.toCountryEntity(countryRequestDto);
        country.setId(id); // Cambia setIdcountry por setId, que es el método correcto según la entidad Country
        return ICountryRepository.save(country)
            .map(accountMapper::toCountryResponseDto);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return ICountryRepository.deleteById(id);
    }
}
