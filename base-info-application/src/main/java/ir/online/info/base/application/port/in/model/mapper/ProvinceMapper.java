package ir.online.info.base.application.port.in.model.mapper;

import io.qoop.domain.model.PageData;
import io.qoop.filter.bean.api.DomainMapper;
import io.qoop.mapper.api.InputMapper;
import io.qoop.mapper.api.MappingContext;
import io.qoop.mapper.api.ResultMapper;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.application.port.in.model.model.cmd.RegisterProvinceCmd;
import ir.online.info.base.application.port.in.model.model.result.ProvinceResult;

@DomainMapper
public class ProvinceMapper implements InputMapper<RegisterProvinceCmd, Province>, ResultMapper<Province, ProvinceResult> {

    @Override
    public Province toDomain(RegisterProvinceCmd cmd, MappingContext context) {
        return Province.builder()
                .name(cmd.getName())
                .code(cmd.getCode())
                .build();
    }

    @Override
    public ProvinceResult toResult(Province domain, MappingContext context) {
        return ProvinceResult.builder()
                .id(domain.getId())
                .country(domain.getCountry().getName())
                .name(domain.getName())
                .code(domain.getCode())
                .build();
    }

    public PageData<ProvinceResult> toResult(PageData<Province> page) {
        return PageData.of(
                page.getTotalElements(),
                page.getTotalPages(),
                page.getContents().stream().map(this::toResult).toList()
        );
    }
}
