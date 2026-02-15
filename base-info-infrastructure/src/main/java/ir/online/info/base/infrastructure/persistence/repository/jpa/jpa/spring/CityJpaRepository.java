package ir.online.info.base.infrastructure.persistence.repository.jpa.jpa.spring;

import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CityEntity;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.ProvinceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CityJpaRepository extends JpaRepository<CityEntity, UUID> {

    Optional<CityEntity> findByNameEqualsIgnoreCase(String name);
    boolean existsByProvinceAndNameEqualsIgnoreCaseAndCodeEqualsIgnoreCase(ProvinceEntity province, String name, String code);

    Page<CityEntity> findAllByProvince(ProvinceEntity province, PageRequest pageRequest);
}
