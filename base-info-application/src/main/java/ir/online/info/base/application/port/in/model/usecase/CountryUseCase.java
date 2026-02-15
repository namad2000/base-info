package ir.online.info.base.application.port.in.model.usecase;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.UseCaseService;
import io.qoop.validation.api.IsValid;
import ir.online.info.base.application.port.in.model.mapper.CountryMapper;
import ir.online.info.base.application.port.in.model.model.cmd.RegisterCountryCmd;
import ir.online.info.base.domain.service.CountryService;
import ir.online.info.base.application.port.in.model.model.result.CountryResult;

import java.util.UUID;

@UseCaseService
public record CountryUseCase(CountryService countryService, CountryMapper countryMapper) {

    /**
     * Register a new country.
     */
    public UUID register(@IsValid RegisterCountryCmd registerCountryCmd) {
        return countryService.register(
                registerCountryCmd.getName(),
                registerCountryCmd.getIsoCode()
        ).getId();
    }

    /**
     * Get all countries sorted by name.
     */
    public PageData<CountryResult> getAllSortedByName(Integer pageNumber, Integer pageSize) {
        return countryMapper.toResult(countryService.getAllSortedByName(
                pageNumber, pageSize
        ));
    }

    public Boolean existById(UUID id) {
        return countryService.existById(id);
    }
}
