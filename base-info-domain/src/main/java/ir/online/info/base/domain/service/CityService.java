package ir.online.info.base.domain.service;

import io.qoop.domain.model.PageData;
import io.qoop.fault.handler.api.exception.DomainException;
import io.qoop.filter.bean.api.DomainService;
import ir.online.info.base.domain.model.City;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.repository.jpa.CityRepository;
import ir.online.info.base.domain.validator.CityValidator;

import java.util.UUID;

import static io.qoop.fault.handler.api.presentation.HttpStatus.NOT_FOUND;
import static ir.online.info.base.domain.exception.CityExceptionCode.CITY_NOT_FOUND;

@DomainService
public record CityService(CityRepository cityRepository, CityValidator cityValidator) {

    /**
     * Register a new city.
     */
    public City register(String name, String code, Province province) {
        cityValidator.validateCityUniqueness(province, name, code);

        City newCity = City.builder()
                .province(province)
                .name(name)
                .code(code)
                .build();

        return cityRepository.save(newCity);
    }

    /**
     * Get user by ID.
     */
    public City getById(UUID id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> DomainException.of(CITY_NOT_FOUND, NOT_FOUND));
    }


    /**
     * Get all cities.
     */
    public PageData<City> getAllByProvince(Integer pageNumber, Integer pageSize) {
        return cityRepository.findAll(pageNumber, pageSize);
    }

    /**
     * Get all cities in provinces.
     */
    public PageData<City> getAllByProvince(Province province, Integer pageNumber, Integer pageSize) {
        return cityRepository.findAllByProvince(province, pageNumber, pageSize);
    }
}
