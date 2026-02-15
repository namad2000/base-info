package ir.online.location.application.port.in.usecase;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.UseCaseService;
import io.qoop.validation.api.IsValid;
import ir.online.identity.domain.model.Country;
import ir.online.identity.domain.service.CountryService;
import ir.online.identity.domain.service.ProvinceService;
import ir.online.location.application.port.in.mapper.ProvinceMapper;
import ir.online.location.application.port.in.model.cmd.RegisterProvinceCmd;
import ir.online.location.application.port.in.model.result.ProvinceResult;

@UseCaseService
public record ProvinceUseCase(
        CountryService countryService,
        ProvinceService provinceService,
        ProvinceMapper provinceMapper) {

    /**
     * Register a new province.
     */
    public Long register(@IsValid RegisterProvinceCmd registerProvinceCmd) {
        Country country = countryService.getById(registerProvinceCmd.getCountryId());
        return provinceService.register(
                registerProvinceCmd.getName(),
                registerProvinceCmd.getCode(),
                country
        ).getId();
    }

    /**
     * Get all provinces in country.
     */
    public PageData<ProvinceResult> getAllByCountry(Country country, Integer pageNumber, Integer pageSize) {
        return provinceMapper.toResult(provinceService.getAll(
                country,
                pageNumber,
                pageSize
        ));
    }
}
