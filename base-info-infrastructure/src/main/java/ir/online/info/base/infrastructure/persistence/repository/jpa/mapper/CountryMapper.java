package ir.online.info.base.infrastructure.persistence.repository.jpa.mapper;

import io.qoop.domain.model.PageData;
import io.qoop.jpa.persistence.mapper.CommonsInfrastructureMapper;
import io.qoop.mapper.core.CommonsMapperConfig;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CountryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.springframework.data.domain.Page;

@Mapper(config = CommonsMapperConfig.class)
public interface CountryMapper extends CommonsInfrastructureMapper<Country, CountryEntity> {

    /* =================================================
       _Base mapping_
       ================================================= */
    @Named("base")
    Country toDomain(CountryEntity entity);

    PageData<Country> toDomain(Page<CountryEntity> pageData);
}
