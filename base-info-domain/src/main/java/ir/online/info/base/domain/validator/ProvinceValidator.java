package ir.online.info.base.domain.validator;


import io.qoop.fault.handler.api.exception.DomainBusinessException;
import io.qoop.filter.bean.api.DomainValidator;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.repository.jpa.ProvinceRepository;

import static ir.online.info.base.domain.exception.ProvinceExceptionCode.PROVINCE_DUPLICATE_IN_COUNTRY;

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
