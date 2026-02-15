package ir.online.info.base.infrastructure.persistence.repository.jpa.jpa.spring;

import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CountryEntity;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.ProvinceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProvinceJpaRepository extends JpaRepository<ProvinceEntity, UUID> {

    Optional<ProvinceEntity> findByName(String name);
    boolean existsByCountryAndNameAndCode(CountryEntity country, String name, String code);

    Page<ProvinceEntity> findAllByCountry(CountryEntity countryEntity, PageRequest page);
}
