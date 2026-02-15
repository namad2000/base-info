package ir.online.info.base.infrastructure.persistence.repository.jpa.mapper;


import io.qoop.jpa.persistence.mapper.CommonsInfrastructureMapper;
import io.qoop.mapper.core.CommonsMapperConfig;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.ProvinceEntity;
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
