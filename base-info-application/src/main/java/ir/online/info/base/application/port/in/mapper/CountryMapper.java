package ir.online.info.base.application.port.in.mapper;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.DomainMapper;
import io.qoop.mapper.api.InputMapper;
import io.qoop.mapper.api.MappingContext;
import io.qoop.mapper.api.ResultMapper;
import ir.online.info.base.application.port.in.model.cmd.RegisterCountryCmd;
import ir.online.info.base.application.port.in.model.result.CountryResult;
import ir.online.info.base.domain.model.Country;

@DomainMapper
public class CountryMapper implements InputMapper<RegisterCountryCmd, Country>, ResultMapper<Country, CountryResult> {

    @Override
    public Country toDomain(RegisterCountryCmd cmd, MappingContext context) {
        return Country.builder()
                .name(cmd.getName())
                .isoCode(cmd.getIsoCode())
                .build();
    }

    @Override
    public CountryResult toResult(Country domain, MappingContext context) {
        return CountryResult.builder()
                .id(domain.getId())
                .name(domain.getName())
                .isoCode(domain.getIsoCode())
                .build();
    }

    public PageData<CountryResult> toResult(PageData<Country> page) {
        return PageData.of(
                page.getTotalElements(),
                page.getTotalPages(),
                page.getContents().stream().map(this::toResult).toList()
        );
    }
}
