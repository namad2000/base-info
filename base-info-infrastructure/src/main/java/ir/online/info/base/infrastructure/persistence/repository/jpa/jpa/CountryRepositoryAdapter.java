package ir.online.info.base.infrastructure.persistence.repository.jpa.jpa;


import io.qoop.domain.model.PageData;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.repository.jpa.CountryRepository;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CountryEntity;
import ir.online.info.base.infrastructure.persistence.repository.jpa.mapper.CountryMapper;
import ir.online.info.base.infrastructure.persistence.repository.jpa.jpa.spring.CountryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CountryRepositoryAdapter implements CountryRepository {

    private final CountryJpaRepository countryJpaRepository;
    private final CountryMapper countryMapper;

    @Override
    public Country save(Country country) {
        CountryEntity countryEntity = countryMapper.toEntity(country);
        countryEntity = countryJpaRepository.save(countryEntity);
        return countryMapper.toDomain(countryEntity);
    }

    @Override
    public Optional<Country> findById(UUID id) {
        return countryJpaRepository.findById(id)
                .map(countryMapper::toDomain);
    }

    @Override
    public Boolean existById(UUID id) {
        return countryJpaRepository.existsById(id);
    }

    @Override
    public PageData<Country> findAll(Integer pageNumber, Integer pageSize) {
        Page<CountryEntity> all = countryJpaRepository.findAll(PageRequest.of(pageNumber, pageSize));
        return PageData.of(
                all.getTotalElements(),
                all.getTotalPages(),
                all.getContent()
                        .stream()
                        .map(countryMapper::toDomain)
                        .toList());
    }

    @Override
    public void delete(Country country, boolean logical) {
        UUID id = country.getId();
        countryJpaRepository.findById(id).ifPresent(countryJpaRepository::delete);
    }

    @Override
    public Optional<Country> findByName(String countryName) {
        return countryJpaRepository.findByNameEqualsIgnoreCase(countryName)
                .map(countryMapper::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return countryJpaRepository.existsByNameEqualsIgnoreCase(name);
    }

    @Override
    public boolean existsByIsoCode(String isoCode) {
        return countryJpaRepository.existsByIsoCodeEqualsIgnoreCase(isoCode);
    }

    @Override
    public PageData<Country> findAllSortedByName(Integer pageNumber, Integer pageSize) {
        return countryMapper.toDomain(countryJpaRepository.findAllByOrderByNameAsc(PageRequest.of(pageNumber, pageSize)));
    }
}
