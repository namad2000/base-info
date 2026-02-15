package ir.online.info.base.application.port.in.model.mapper;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.DomainMapper;
import io.qoop.mapper.api.InputMapper;
import io.qoop.mapper.api.MappingContext;
import io.qoop.mapper.api.ResultMapper;
import ir.online.info.base.domain.model.City;
import ir.online.info.base.application.port.in.model.model.cmd.RegisterCityCmd;
import ir.online.info.base.application.port.in.model.model.result.CityResult;

@DomainMapper
public class CityMapper implements InputMapper<RegisterCityCmd, City>, ResultMapper<City, CityResult> {

    @Override
    public City toDomain(RegisterCityCmd cmd, MappingContext context) {
        return City.builder()
                .name(cmd.getName())
                .code(cmd.getCode())
                .build();
    }

    @Override
    public CityResult toResult(City domain, MappingContext context) {
        return CityResult.builder()
                .id(domain.getId())
                .province(domain.getProvince().getName())
                .name(domain.getName())
                .code(domain.getCode())
                .build();
    }

    public PageData<CityResult> toResult(PageData<City> page) {
        return PageData.of(
                page.getTotalElements(),
                page.getTotalPages(),
                page.getContents().stream().map(this::toResult).toList()
        );
    }
}
