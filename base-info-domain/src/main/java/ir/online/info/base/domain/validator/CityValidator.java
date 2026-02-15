package ir.online.info.base.domain.validator;


import io.qoop.fault.handler.api.exception.DomainBusinessException;
import io.qoop.filter.bean.api.DomainValidator;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.repository.jpa.CityRepository;

import static ir.online.info.base.domain.exception.CityExceptionCode.CITY_DUPLICATE_IN_PROVINCE;

@DomainValidator
public record CityValidator(CityRepository cityRepository) {


    /**
     * Validate uniqueness city in province by name and code.
     */
    public void validateCityUniqueness(Province province, String name, String code) {
        if (cityRepository.existsByProvinceAndNameAndCode(province, name, code)) {
            throw DomainBusinessException.withParams(CITY_DUPLICATE_IN_PROVINCE, province, name, code);
        }
    }
}
