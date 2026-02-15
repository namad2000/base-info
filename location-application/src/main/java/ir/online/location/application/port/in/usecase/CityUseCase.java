package ir.online.location.application.port.in.usecase;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.UseCaseService;
import io.qoop.validation.api.IsValid;
import ir.online.identity.domain.model.Province;
import ir.online.identity.domain.service.CityService;
import ir.online.identity.domain.service.ProvinceService;
import ir.online.location.application.port.in.mapper.CityMapper;
import ir.online.location.application.port.in.model.cmd.RegisterCityCmd;
import ir.online.location.application.port.in.model.result.CityResult;

@UseCaseService
public record CityUseCase(ProvinceService provinceService, CityService cityService, CityMapper cityMapper) {

    /**
     * Register a new city.
     */
    public Long register(@IsValid RegisterCityCmd registerCityCmd) {
        Province province = provinceService.getById(registerCityCmd.getProvinceId());
        return cityService.register(
                registerCityCmd.getName(),
                registerCityCmd.getCode(),
                province
        ).getId();
    }

    /**
     * Get all cities in province.
     */
    public PageData<CityResult> getAllByProvince(Province province, Integer pageNumber, Integer pageSize) {
        return cityMapper.toResult(cityService.getAllByProvince(
                province,
                pageNumber,
                pageSize
        ));
    }
}
