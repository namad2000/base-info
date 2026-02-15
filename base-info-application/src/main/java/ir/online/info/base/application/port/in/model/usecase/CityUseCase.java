package ir.online.info.base.application.port.in.model.usecase;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.UseCaseService;
import io.qoop.validation.api.IsValid;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.service.CityService;
import ir.online.info.base.domain.service.ProvinceService;
import ir.online.info.base.application.port.in.model.mapper.CityMapper;
import ir.online.info.base.application.port.in.model.model.cmd.RegisterCityCmd;
import ir.online.info.base.application.port.in.model.model.result.CityResult;

import java.util.UUID;

@UseCaseService
public record CityUseCase(ProvinceService provinceService, CityService cityService, CityMapper cityMapper) {

    /**
     * Register a new city.
     */
    public UUID register(@IsValid RegisterCityCmd registerCityCmd) {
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
