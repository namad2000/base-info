package ir.online.identity.domain.validator;


import io.qoop.fault.handler.api.exception.DomainBusinessException;
import io.qoop.filter.bean.api.DomainValidator;
import ir.online.identity.domain.repository.jpa.CountryRepository;
import static ir.online.identity.domain.exception.CountryExceptionCode.*;

@DomainValidator
public record CountryValidator(CountryRepository countryRepository) {


    /**
     * Check if name is unique.
     */
    public void validateNameUnique(String name) {
        if (countryRepository.existsByName(name)) {
            throw DomainBusinessException.withParams(COUNTRY_DUPLICATED, name);
        }
    }

    /**
     * Check if iso-code is unique.
     */
    public void validateIsoCodeUnique(String isoCode) {
        if (countryRepository.existsByIsoCode(isoCode)) {
            throw DomainBusinessException.withParams(COUNTRY_ISO_CODE_DUPLICATED, isoCode);
        }
    }

    public void validateCountryUniqueness(String name, String isoCode) {
        validateNameUnique(name);
        validateIsoCodeUnique(isoCode);
    }
}
