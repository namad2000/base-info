package ir.online.info.base.domain.service;

import io.qoop.domain.model.PageData;
import io.qoop.fault.handler.api.exception.DomainException;
import io.qoop.fault.handler.api.presentation.HttpStatus;
import io.qoop.filter.bean.api.DomainService;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.repository.jpa.CountryRepository;
import ir.online.info.base.domain.validator.CountryValidator;

import java.util.UUID;

import static ir.online.info.base.domain.exception.CountryExceptionCode.COUNTRY_NOT_FOUND;

@DomainService
public record CountryService(CountryRepository countryRepository, CountryValidator countryValidator) {

    /**
     * Register a new province.
     */
    public Country register(String name, String isoCode) {
        countryValidator.validateCountryUniqueness(name, isoCode);

        Country newCountry = Country.builder()
                .name(name)
                .isoCode(isoCode)
                .build();

        return countryRepository.save(newCountry);
    }

    /**
     * Find a country by its name.
     */
    public Country getByName(String name) {
        return countryRepository.findByName(name)
                .orElseThrow(() -> DomainException.of(COUNTRY_NOT_FOUND, HttpStatus.NOT_FOUND));
    }

    public PageData<Country> getAllSortedByName(Integer pageNumber, Integer pageSize) {
        return countryRepository.findAllSortedByName(pageNumber, pageSize);
    }

    public Country getById(UUID countryId) {
        return countryRepository.findById(countryId)
                .orElseThrow(() -> DomainException.of(COUNTRY_NOT_FOUND, HttpStatus.NOT_FOUND));
    }

    public Boolean existById(UUID countryId) {
        return countryRepository.existById(countryId);
    }
}
