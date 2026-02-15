package ir.online.info.base.infrastructure.persistence.mapper;


import io.qoop.jpa.persistence.mapper.CommonsInfrastructureMapper;
import io.qoop.mapper.core.CommonsMapperConfig;
import ir.online.info.base.domain.model.City;
import ir.online.info.base.infrastructure.persistence.entity.CityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(config = CommonsMapperConfig.class)
public interface CityMapper extends CommonsInfrastructureMapper<City, CityEntity> {

    /* =================================================
     * Base mapping
     * ================================================= */
    @Named("base")
    City toDomain(CityEntity entity);
}
