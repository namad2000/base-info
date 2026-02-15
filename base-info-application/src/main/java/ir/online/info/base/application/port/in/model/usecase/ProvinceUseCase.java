package ir.online.info.base.application.port.in.model.usecase;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.UseCaseService;
import io.qoop.validation.api.IsValid;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.service.CountryService;
import ir.online.info.base.domain.service.ProvinceService;
import ir.online.info.base.application.port.in.model.mapper.ProvinceMapper;
import ir.online.info.base.application.port.in.model.model.cmd.RegisterProvinceCmd;
import ir.online.info.base.application.port.in.model.model.result.ProvinceResult;

import java.util.UUID;

@UseCaseService
public record ProvinceUseCase(
        CountryService countryService,
        ProvinceService provinceService,
        ProvinceMapper provinceMapper) {

    /**
     * Register a new province.
     */
    public UUID register(@IsValid RegisterProvinceCmd registerProvinceCmd) {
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
