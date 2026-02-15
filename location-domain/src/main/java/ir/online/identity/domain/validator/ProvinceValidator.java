package ir.online.identity.domain.validator;


import io.qoop.fault.handler.api.exception.DomainBusinessException;
import io.qoop.filter.bean.api.DomainValidator;
import ir.online.identity.domain.model.Country;
import ir.online.identity.domain.repository.jpa.ProvinceRepository;

import static ir.online.identity.domain.exception.ProvinceExceptionCode.PROVINCE_DUPLICATE_IN_COUNTRY;

@DomainValidator
public record ProvinceValidator(ProvinceRepository provinceRepository) {

    /**
     * Validate uniqueness province in country by name and code.
     */
    public void validateProvinceUniqueness(Country country, String name, String code) {
        if (provinceRepository.existsByCountryAndNameAndCode(country, name, code)) {
            throw DomainBusinessException.withParams(PROVINCE_DUPLICATE_IN_COUNTRY, country, name, code);
        }
    }
}
