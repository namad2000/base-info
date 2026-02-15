package ir.online.info.base.domain.service;

import io.qoop.domain.model.PageData;
import io.qoop.fault.handler.api.exception.DomainException;
import io.qoop.filter.bean.api.DomainService;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.repository.jpa.ProvinceRepository;
import ir.online.info.base.domain.validator.ProvinceValidator;

import java.util.UUID;

import static io.qoop.fault.handler.api.presentation.HttpStatus.NOT_FOUND;
import static ir.online.info.base.domain.exception.ProvinceExceptionCode.PROVINCE_NOT_FOUND;

@DomainService
public record ProvinceService(ProvinceRepository provinceRepository, ProvinceValidator provinceValidator) {

    /**
     * Register a new province.
     */
    public Province register(String name, String code, Country country) {
        provinceValidator.validateProvinceUniqueness(country, name, code);

        Province newProvince = Province.builder()
                .country(country)
                .name(name)
                .code(code)
                .build();

        return provinceRepository.save(newProvince);
    }

    /**
     * Get user by ID.
     */
    public Province getById(UUID id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> DomainException.of(PROVINCE_NOT_FOUND, NOT_FOUND));
    }


    /**
     * Get all provinces.
     */
    public PageData<Province> getAll(Country country, Integer pageNumber, Integer pageSize) {
        return provinceRepository.findAllByCountry(country, pageNumber, pageSize);
    }
}
