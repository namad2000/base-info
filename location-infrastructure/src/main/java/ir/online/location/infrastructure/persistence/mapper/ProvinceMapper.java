package ir.online.location.infrastructure.persistence.mapper;


import io.qoop.jpa.persistence.mapper.CommonsInfrastructureMapper;
import io.qoop.mapper.core.CommonsMapperConfig;
import ir.online.identity.domain.model.Province;
import ir.online.location.infrastructure.persistence.entity.ProvinceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(config = CommonsMapperConfig.class)
public interface ProvinceMapper extends CommonsInfrastructureMapper<Province, ProvinceEntity> {

    /* =================================================
     * Base mapping
     * ================================================= */
    @Named("base")
    Province toDomain(ProvinceEntity entity);
}
